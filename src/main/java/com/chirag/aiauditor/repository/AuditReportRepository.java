package com.chirag.aiauditor.repository;

import com.chirag.aiauditor.entity.AuditReport;
import com.chirag.aiauditor.enums.RiskTier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditReportRepository extends JpaRepository<AuditReport, String> {

    List<AuditReport> findByModelId(String modelId);

    List<AuditReport> findByRiskTier(RiskTier riskTier);

    List<AuditReport> findByModelIdOrderByAuditedAtDesc(String modelId);
}
