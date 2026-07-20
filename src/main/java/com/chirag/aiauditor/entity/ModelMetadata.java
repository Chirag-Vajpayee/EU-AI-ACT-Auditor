package com.chirag.aiauditor.entity;

import com.chirag.aiauditor.enums.UseCaseDomain;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "model_metadata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModelMetadata {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String modelName;

    @Column(nullable = false)
    private String modelVersion;

    @Column(nullable = false)
    private String organization;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UseCaseDomain useCaseDomain;

    // Model type info
    @Column(nullable = false)
    private String modelType; // e.g., "Logistic Regression", "Random Forest", "Neural Network"

    @Column(nullable = false)
    private String frameworkUsed; // e.g., "scikit-learn", "PyTorch", "TensorFlow"

    // Training data stats
    private Integer trainingDataSize;
    private Integer numberOfFeatures;
    private Boolean containsSensitiveAttributes;

    @Column(columnDefinition = "TEXT")
    private String sensitiveAttributesList; // comma-separated: "age,gender,race"

    // Performance metrics (provided by the user)
    private Double accuracy;
    private Double precision;
    private Double recall;
    private Double f1Score;
    private Double rocAuc;

    // Fairness metrics (provided by the user)
    private Double selectionRate;
    private Double selectionRateMinority;
    private Double selectionRateMajority;
    private Double disparateImpactRatio;

    // Deployment info
    private Boolean isDeployed;
    private String deploymentRegion; // e.g., "EU", "US", "Global"
    private Integer estimatedAffectedPersons;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
