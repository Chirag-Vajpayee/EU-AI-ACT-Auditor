package com.chirag.aiauditor.repository;

import com.chirag.aiauditor.entity.ModelMetadata;
import com.chirag.aiauditor.enums.UseCaseDomain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModelMetadataRepository extends JpaRepository<ModelMetadata, String> {

    List<ModelMetadata> findByOrganization(String organization);

    List<ModelMetadata> findByUseCaseDomain(UseCaseDomain useCaseDomain);

    List<ModelMetadata> findByModelNameContainingIgnoreCase(String modelName);

    List<ModelMetadata> findByIsDeployedTrue();

    List<ModelMetadata> findByDeploymentRegion(String deploymentRegion);
}
