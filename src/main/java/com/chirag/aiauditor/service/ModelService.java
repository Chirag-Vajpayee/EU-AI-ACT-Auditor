package com.chirag.aiauditor.service;

import com.chirag.aiauditor.dto.request.ModelMetadataRequest;
import com.chirag.aiauditor.dto.response.ModelMetadataResponse;
import com.chirag.aiauditor.enums.UseCaseDomain;

import java.util.List;

public interface ModelService {

    ModelMetadataResponse registerModel(ModelMetadataRequest request);

    ModelMetadataResponse getModelById(String id);

    List<ModelMetadataResponse> getAllModels();

    List<ModelMetadataResponse> getModelsByOrganization(String organization);

    List<ModelMetadataResponse> getModelsByDomain(UseCaseDomain domain);

    ModelMetadataResponse updateModel(String id, ModelMetadataRequest request);

    void deleteModel(String id);
}
