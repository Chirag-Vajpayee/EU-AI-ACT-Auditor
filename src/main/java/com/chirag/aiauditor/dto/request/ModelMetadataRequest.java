package com.chirag.aiauditor.dto.request;

import com.chirag.aiauditor.enums.UseCaseDomain;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModelMetadataRequest {

    @NotBlank(message = "Model name is required")
    @Size(max = 255, message = "Model name must not exceed 255 characters")
    private String modelName;

    @NotBlank(message = "Model version is required")
    private String modelVersion;

    @NotBlank(message = "Organization name is required")
    private String organization;

    private String description;

    @NotNull(message = "Use case domain is required")
    private UseCaseDomain useCaseDomain;

    @NotBlank(message = "Model type is required")
    private String modelType;

    @NotBlank(message = "Framework used is required")
    private String frameworkUsed;

    // Training data stats
    @Positive(message = "Training data size must be positive")
    private Integer trainingDataSize;

    @Positive(message = "Number of features must be positive")
    private Integer numberOfFeatures;

    private Boolean containsSensitiveAttributes;
    private List<String> sensitiveAttributes;

    // Performance metrics
    @DecimalMin(value = "0.0") @DecimalMax(value = "1.0")
    private Double accuracy;

    @DecimalMin(value = "0.0") @DecimalMax(value = "1.0")
    private Double precision;

    @DecimalMin(value = "0.0") @DecimalMax(value = "1.0")
    private Double recall;

    @DecimalMin(value = "0.0") @DecimalMax(value = "1.0")
    private Double f1Score;

    @DecimalMin(value = "0.0") @DecimalMax(value = "1.0")
    private Double rocAuc;

    // Fairness metrics
    @DecimalMin(value = "0.0") @DecimalMax(value = "1.0")
    private Double selectionRate;

    @DecimalMin(value = "0.0") @DecimalMax(value = "1.0")
    private Double selectionRateMinority;

    @DecimalMin(value = "0.0") @DecimalMax(value = "1.0")
    private Double selectionRateMajority;

    @DecimalMin(value = "0.0")
    private Double disparateImpactRatio;

    // Deployment info
    private Boolean isDeployed;
    private String deploymentRegion;

    @PositiveOrZero
    private Integer estimatedAffectedPersons;
}
