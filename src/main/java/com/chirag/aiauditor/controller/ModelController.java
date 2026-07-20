package com.chirag.aiauditor.controller;

import com.chirag.aiauditor.dto.request.ModelMetadataRequest;
import com.chirag.aiauditor.dto.response.ApiResponse;
import com.chirag.aiauditor.dto.response.ModelMetadataResponse;
import com.chirag.aiauditor.enums.UseCaseDomain;
import com.chirag.aiauditor.service.ModelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/models")
@RequiredArgsConstructor
@Tag(name = "Model Management", description = "Register and manage ML model metadata for EU AI Act compliance auditing")
public class ModelController {

    private final ModelService modelService;

    @PostMapping
    @Operation(summary = "Register a new ML model", description = "Submit model metadata for EU AI Act compliance evaluation")
    public ResponseEntity<ApiResponse<ModelMetadataResponse>> registerModel(
            @Valid @RequestBody ModelMetadataRequest request) {

        ModelMetadataResponse response = modelService.registerModel(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Model registered successfully"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get model by ID")
    public ResponseEntity<ApiResponse<ModelMetadataResponse>> getModel(@PathVariable String id) {
        ModelMetadataResponse response = modelService.getModelById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Model retrieved successfully"));
    }

    @GetMapping
    @Operation(summary = "Get all registered models")
    public ResponseEntity<ApiResponse<List<ModelMetadataResponse>>> getAllModels() {
        List<ModelMetadataResponse> models = modelService.getAllModels();
        return ResponseEntity.ok(ApiResponse.success(models, "Models retrieved successfully"));
    }

    @GetMapping("/organization/{organization}")
    @Operation(summary = "Get models by organization")
    public ResponseEntity<ApiResponse<List<ModelMetadataResponse>>> getModelsByOrganization(
            @PathVariable String organization) {

        List<ModelMetadataResponse> models = modelService.getModelsByOrganization(organization);
        return ResponseEntity.ok(ApiResponse.success(models, "Models retrieved successfully"));
    }

    @GetMapping("/domain/{domain}")
    @Operation(summary = "Get models by use case domain")
    public ResponseEntity<ApiResponse<List<ModelMetadataResponse>>> getModelsByDomain(
            @PathVariable UseCaseDomain domain) {

        List<ModelMetadataResponse> models = modelService.getModelsByDomain(domain);
        return ResponseEntity.ok(ApiResponse.success(models, "Models retrieved successfully"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update model metadata")
    public ResponseEntity<ApiResponse<ModelMetadataResponse>> updateModel(
            @PathVariable String id,
            @Valid @RequestBody ModelMetadataRequest request) {

        ModelMetadataResponse response = modelService.updateModel(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Model updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a model")
    public ResponseEntity<ApiResponse<Void>> deleteModel(@PathVariable String id) {
        modelService.deleteModel(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Model deleted successfully"));
    }
}
