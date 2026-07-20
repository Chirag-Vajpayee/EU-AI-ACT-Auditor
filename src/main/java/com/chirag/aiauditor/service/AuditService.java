package com.chirag.aiauditor.service;

import com.chirag.aiauditor.entity.AuditReport;
import com.chirag.aiauditor.entity.ModelMetadata;
import com.chirag.aiauditor.enums.AuditStatus;
import com.chirag.aiauditor.enums.RiskTier;
import com.chirag.aiauditor.repository.AuditReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final FairnessEngine fairnessEngine;
    private final RiskClassifier riskClassifier;
    private final AuditReportRepository auditReportRepository;

    public AuditReport auditModel(ModelMetadata model) {

        // Step 1: Classify risk based on what the AI does
        RiskTier riskTier = riskClassifier.classifyRisk(model.getUseCaseDomain());

        // Step 2: Generate fairness summary paragraph
        String fairnessSummary = fairnessEngine.generateFairnessSummary(
                model.getSelectionRateMinority(),
                model.getSelectionRateMajority(),
                model.getDisparateImpactRatio(),
                model.getContainsSensitiveAttributes()
        );

        // Step 3: Compute ratio and fairness test (only if data exists)
        Double computedRatio = null;
        Boolean passesFairness = null;

        if (model.getSelectionRateMinority() != null && model.getSelectionRateMajority() != null) {
            computedRatio = fairnessEngine.calculateDisparateImpactRatio(
                    model.getSelectionRateMinority(),
                    model.getSelectionRateMajority()
            );
            passesFairness = fairnessEngine.passesDisparateImpactTest(computedRatio);
        }

        // Step 4: Build the report object using builder pattern
        AuditReport report = AuditReport.builder()
                .model(model)
                .riskTier(riskTier)
                .status(AuditStatus.COMPLETED)
                .passesDisparateImpactTest(passesFairness)
                .computedDisparateImpactRatio(computedRatio)
                .fairnessSummary(fairnessSummary)
                .riskClassificationReasoning(
                        "Model classified as " + riskTier.getLabel()
                                + " because its use case domain ("
                                + model.getUseCaseDomain().getDescription()
                                + ") " + riskTier.getDescription()
                )
                .complianceScore(calculateComplianceScore(riskTier, passesFairness))
                .overallSummary(buildOverallSummary(riskTier, passesFairness, fairnessSummary))
                .build();

        // Step 5: Save to database and return
        return auditReportRepository.save(report);
    }

    // Helper: generates a score from 0-100
    private Integer calculateComplianceScore(RiskTier riskTier, Boolean passesFairness) {
        int score = 100;

        // Deduct based on risk tier
        switch (riskTier) {
            case UNACCEPTABLE: score -= 60; break;
            case HIGH: score -= 30; break;
            case LIMITED: score -= 10; break;
            case MINIMAL: break;
        }

        // Deduct if fairness test fails
        if (Boolean.FALSE.equals(passesFairness)) {
            score -= 25;
        }

        // No fairness data provided at all
        if (passesFairness == null) {
            score -= 10;
        }

        return Math.max(score, 0);
    }

    // Helper: builds a readable summary paragraph
    private String buildOverallSummary(RiskTier riskTier, Boolean passesFairness, String fairnessSummary) {
        StringBuilder sb = new StringBuilder();

        sb.append("Risk Classification: ").append(riskTier.getLabel()).append(". ");
        sb.append(riskTier.getDescription()).append(". ");

        if (Boolean.TRUE.equals(passesFairness)) {
            sb.append("The model passes the disparate impact fairness test. ");
        } else if (Boolean.FALSE.equals(passesFairness)) {
            sb.append("The model FAILS the disparate impact fairness test. Remediation is required. ");
        } else {
            sb.append("No fairness metrics were provided for assessment. ");
        }

        sb.append(fairnessSummary);

        return sb.toString();
    }
}