package com.chirag.aiauditor.dto.response;

import com.chirag.aiauditor.enums.UseCaseDomain;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModelMetadataResponse {

    private String id;
    private String modelName;
    private String modelVersion;
    private String organization;
    private String description;
    private UseCaseDomain useCaseDomain;
    private String useCaseDomainDescription;
    private String modelType;
    private String frameworkUsed;

    // Training data stats
    private Integer trainingDataSize;
    private Integer numberOfFeatures;
    private Boolean containsSensitiveAttributes;
    private List<String> sensitiveAttributes;

    // Performance metrics
    private Double accuracy;
    private Double precision;
    private Double recall;
    private Double f1Score;
    private Double rocAuc;

    // Fairness metrics
    private Double selectionRate;
    private Double selectionRateMinority;
    private Double selectionRateMajority;
    private Double disparateImpactRatio;

    // Deployment info
    private Boolean isDeployed;
    private String deploymentRegion;
    private Integer estimatedAffectedPersons;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
