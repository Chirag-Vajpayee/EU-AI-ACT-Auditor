package com.chirag.aiauditor.service.impl;

import com.chirag.aiauditor.dto.request.ModelMetadataRequest;
import com.chirag.aiauditor.dto.response.ModelMetadataResponse;
import com.chirag.aiauditor.entity.ModelMetadata;
import com.chirag.aiauditor.enums.UseCaseDomain;
import com.chirag.aiauditor.exception.ResourceNotFoundException;
import com.chirag.aiauditor.repository.ModelMetadataRepository;
import com.chirag.aiauditor.service.ModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ModelServiceImpl implements ModelService {

    private final ModelMetadataRepository modelRepository;

    @Override
    @Transactional
    public ModelMetadataResponse registerModel(ModelMetadataRequest request) {
        ModelMetadata entity = mapToEntity(request);
        ModelMetadata saved = modelRepository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ModelMetadataResponse getModelById(String id) {
        ModelMetadata entity = modelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Model", "id", id));
        return mapToResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModelMetadataResponse> getAllModels() {
        return modelRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModelMetadataResponse> getModelsByOrganization(String organization) {
        return modelRepository.findByOrganization(organization).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModelMetadataResponse> getModelsByDomain(UseCaseDomain domain) {
        return modelRepository.findByUseCaseDomain(domain).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ModelMetadataResponse updateModel(String id, ModelMetadataRequest request) {
        ModelMetadata existing = modelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Model", "id", id));

        updateEntityFromRequest(existing, request);
        ModelMetadata updated = modelRepository.save(existing);
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public void deleteModel(String id) {
        if (!modelRepository.existsById(id)) {
            throw new ResourceNotFoundException("Model", "id", id);
        }
        modelRepository.deleteById(id);
    }

    // --- Mapping helpers ---

    private ModelMetadata mapToEntity(ModelMetadataRequest request) {
        return ModelMetadata.builder()
                .modelName(request.getModelName())
                .modelVersion(request.getModelVersion())
                .organization(request.getOrganization())
                .description(request.getDescription())
                .useCaseDomain(request.getUseCaseDomain())
                .modelType(request.getModelType())
                .frameworkUsed(request.getFrameworkUsed())
                .trainingDataSize(request.getTrainingDataSize())
                .numberOfFeatures(request.getNumberOfFeatures())
                .containsSensitiveAttributes(request.getContainsSensitiveAttributes())
                .sensitiveAttributesList(
                        request.getSensitiveAttributes() != null
                                ? String.join(",", request.getSensitiveAttributes())
                                : null
                )
                .accuracy(request.getAccuracy())
                .precision(request.getPrecision())
                .recall(request.getRecall())
                .f1Score(request.getF1Score())
                .rocAuc(request.getRocAuc())
                .selectionRate(request.getSelectionRate())
                .selectionRateMinority(request.getSelectionRateMinority())
                .selectionRateMajority(request.getSelectionRateMajority())
                .disparateImpactRatio(request.getDisparateImpactRatio())
                .isDeployed(request.getIsDeployed())
                .deploymentRegion(request.getDeploymentRegion())
                .estimatedAffectedPersons(request.getEstimatedAffectedPersons())
                .build();
    }

    private void updateEntityFromRequest(ModelMetadata entity, ModelMetadataRequest request) {
        entity.setModelName(request.getModelName());
        entity.setModelVersion(request.getModelVersion());
        entity.setOrganization(request.getOrganization());
        entity.setDescription(request.getDescription());
        entity.setUseCaseDomain(request.getUseCaseDomain());
        entity.setModelType(request.getModelType());
        entity.setFrameworkUsed(request.getFrameworkUsed());
        entity.setTrainingDataSize(request.getTrainingDataSize());
        entity.setNumberOfFeatures(request.getNumberOfFeatures());
        entity.setContainsSensitiveAttributes(request.getContainsSensitiveAttributes());
        entity.setSensitiveAttributesList(
                request.getSensitiveAttributes() != null
                        ? String.join(",", request.getSensitiveAttributes())
                        : null
        );
        entity.setAccuracy(request.getAccuracy());
        entity.setPrecision(request.getPrecision());
        entity.setRecall(request.getRecall());
        entity.setF1Score(request.getF1Score());
        entity.setRocAuc(request.getRocAuc());
        entity.setSelectionRate(request.getSelectionRate());
        entity.setSelectionRateMinority(request.getSelectionRateMinority());
        entity.setSelectionRateMajority(request.getSelectionRateMajority());
        entity.setDisparateImpactRatio(request.getDisparateImpactRatio());
        entity.setIsDeployed(request.getIsDeployed());
        entity.setDeploymentRegion(request.getDeploymentRegion());
        entity.setEstimatedAffectedPersons(request.getEstimatedAffectedPersons());
    }

    private ModelMetadataResponse mapToResponse(ModelMetadata entity) {
        List<String> sensitiveAttrs = null;
        if (entity.getSensitiveAttributesList() != null && !entity.getSensitiveAttributesList().isBlank()) {
            sensitiveAttrs = Arrays.asList(entity.getSensitiveAttributesList().split(","));
        }

        return ModelMetadataResponse.builder()
                .id(entity.getId())
                .modelName(entity.getModelName())
                .modelVersion(entity.getModelVersion())
                .organization(entity.getOrganization())
                .description(entity.getDescription())
                .useCaseDomain(entity.getUseCaseDomain())
                .useCaseDomainDescription(entity.getUseCaseDomain().getDescription())
                .modelType(entity.getModelType())
                .frameworkUsed(entity.getFrameworkUsed())
                .trainingDataSize(entity.getTrainingDataSize())
                .numberOfFeatures(entity.getNumberOfFeatures())
                .containsSensitiveAttributes(entity.getContainsSensitiveAttributes())
                .sensitiveAttributes(sensitiveAttrs)
                .accuracy(entity.getAccuracy())
                .precision(entity.getPrecision())
                .recall(entity.getRecall())
                .f1Score(entity.getF1Score())
                .rocAuc(entity.getRocAuc())
                .selectionRate(entity.getSelectionRate())
                .selectionRateMinority(entity.getSelectionRateMinority())
                .selectionRateMajority(entity.getSelectionRateMajority())
                .disparateImpactRatio(entity.getDisparateImpactRatio())
                .isDeployed(entity.getIsDeployed())
                .deploymentRegion(entity.getDeploymentRegion())
                .estimatedAffectedPersons(entity.getEstimatedAffectedPersons())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
