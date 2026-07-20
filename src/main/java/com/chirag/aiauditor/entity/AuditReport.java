package com.chirag.aiauditor.entity;

import com.chirag.aiauditor.enums.AuditStatus;
import com.chirag.aiauditor.enums.RiskTier;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_reports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditReport {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "model_id", nullable = false)
    private ModelMetadata model;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RiskTier riskTier;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuditStatus status;

    // Fairness assessment
    private Boolean passesDisparateImpactTest; // 80% rule
    private Double computedDisparateImpactRatio;

    @Column(columnDefinition = "TEXT")
    private String fairnessSummary;

    // Risk classification reasoning
    @Column(columnDefinition = "TEXT")
    private String riskClassificationReasoning;

    // Compliance obligations
    @Column(columnDefinition = "TEXT")
    private String complianceObligations; // JSON array of obligations

    // Overall summary
    @Column(columnDefinition = "TEXT")
    private String overallSummary;

    private Integer complianceScore; // 0-100

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime auditedAt;
}
