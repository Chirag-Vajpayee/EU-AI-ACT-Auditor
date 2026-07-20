package com.chirag.aiauditor.controller;

import com.chirag.aiauditor.dto.response.ApiResponse;
import com.chirag.aiauditor.entity.AuditReport;
import com.chirag.aiauditor.entity.ModelMetadata;
import com.chirag.aiauditor.exception.ResourceNotFoundException;
import com.chirag.aiauditor.repository.AuditReportRepository;
import com.chirag.aiauditor.repository.ModelMetadataRepository;
import com.chirag.aiauditor.service.AuditService;
import com.chirag.aiauditor.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/audits")
@RequiredArgsConstructor
@Tag(name = "Compliance Auditing", description = "Trigger and retrieve EU AI Act compliance audits")
public class AuditController {

    private final AuditService auditService;
    private final ModelMetadataRepository modelMetadataRepository;
    private final AuditReportRepository auditReportRepository;
    private final ReportService reportService;

    @PostMapping("/model/{modelId}")
    @Operation(summary = "Trigger compliance audit for a model")
    public ResponseEntity<ApiResponse<AuditReport>> triggerAudit(@PathVariable String modelId) {

        ModelMetadata model = modelMetadataRepository.findById(modelId)
                .orElseThrow(() -> new ResourceNotFoundException("Model", "id", modelId));

        AuditReport report = auditService.auditModel(model);

        return ResponseEntity.ok(ApiResponse.success(report, "Audit completed successfully"));
    }

    @GetMapping("/model/{modelId}")
    @Operation(summary = "Get audit reports for a model")
    public ResponseEntity<ApiResponse<List<AuditReport>>> getAuditReports(@PathVariable String modelId) {

        List<AuditReport> reports = auditReportRepository.findByModelIdOrderByAuditedAtDesc(modelId);

        return ResponseEntity.ok(ApiResponse.success(reports, "Audit reports retrieved successfully"));
    }

    @GetMapping("/report/{auditId}/pdf")
    @Operation(summary = "Download PDF compliance report")
    public ResponseEntity<byte[]> downloadPdfReport(@PathVariable String auditId) {

        AuditReport report = auditReportRepository.findById(auditId)
                .orElseThrow(() -> new ResourceNotFoundException("Audit Report", "id", auditId));

        byte[] pdfBytes = reportService.generatePdfReport(report);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment",
                "compliance-report-" + auditId + ".pdf");

        return ResponseEntity.ok().headers(headers).body(pdfBytes);
    }
}