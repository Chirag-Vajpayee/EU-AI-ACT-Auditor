package com.chirag.aiauditor.service;

import com.chirag.aiauditor.entity.AuditReport;
import com.chirag.aiauditor.entity.ModelMetadata;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

@Service
public class ReportService {

    // Define reusable fonts
    private static final Font TITLE_FONT = new Font(Font.HELVETICA, 22, Font.BOLD, new Color(25, 25, 112));
    private static final Font HEADING_FONT = new Font(Font.HELVETICA, 14, Font.BOLD, new Color(44, 62, 80));
    private static final Font NORMAL_FONT = new Font(Font.HELVETICA, 11, Font.NORMAL, Color.BLACK);
    private static final Font BOLD_FONT = new Font(Font.HELVETICA, 11, Font.BOLD, Color.BLACK);
    private static final Font PASS_FONT = new Font(Font.HELVETICA, 12, Font.BOLD, new Color(39, 174, 96));
    private static final Font FAIL_FONT = new Font(Font.HELVETICA, 12, Font.BOLD, new Color(192, 57, 43));

    public byte[] generatePdfReport(AuditReport report) {

        // ByteArrayOutputStream holds the PDF in memory as raw bytes
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Create an A4 document with margins
        Document document = new Document(PageSize.A4, 50, 50, 50, 50);

        try {
            PdfWriter.getInstance(document, outputStream);
            document.open();

            ModelMetadata model = report.getModel();

            // --- Title ---
            Paragraph title = new Paragraph("EU AI Act Compliance Report", TITLE_FONT);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(5);
            document.add(title);

            Paragraph subtitle = new Paragraph("Automated Audit Report",
                    new Font(Font.HELVETICA, 12, Font.NORMAL, Color.GRAY));
            subtitle.setAlignment(Element.ALIGN_CENTER);
            subtitle.setSpacingAfter(20);
            document.add(subtitle);

            // --- Horizontal line ---
            document.add(new Paragraph(" "));

            // --- Model Information Section ---
            document.add(createSectionHeading("1. Model Information"));
            PdfPTable modelTable = new PdfPTable(2);
            modelTable.setWidthPercentage(100);
            modelTable.setWidths(new float[]{35, 65});
            modelTable.setSpacingAfter(15);

            addTableRow(modelTable, "Model Name", model.getModelName());
            addTableRow(modelTable, "Version", model.getModelVersion());
            addTableRow(modelTable, "Organization", model.getOrganization());
            addTableRow(modelTable, "Description", model.getDescription() != null ? model.getDescription() : "N/A");
            addTableRow(modelTable, "Model Type", model.getModelType());
            addTableRow(modelTable, "Framework", model.getFrameworkUsed());
            addTableRow(modelTable, "Use Case Domain", model.getUseCaseDomain().getDescription());
            addTableRow(modelTable, "Deployment Region", model.getDeploymentRegion() != null ? model.getDeploymentRegion() : "N/A");
            addTableRow(modelTable, "Deployed", model.getIsDeployed() != null && model.getIsDeployed() ? "Yes" : "No");
            addTableRow(modelTable, "Affected Persons", model.getEstimatedAffectedPersons() != null ? model.getEstimatedAffectedPersons().toString() : "N/A");

            document.add(modelTable);

            // --- Risk Classification Section ---
            document.add(createSectionHeading("2. Risk Classification"));

            String riskLabel = report.getRiskTier().getLabel();
            Font riskFont = switch (report.getRiskTier()) {
                case UNACCEPTABLE -> FAIL_FONT;
                case HIGH -> new Font(Font.HELVETICA, 12, Font.BOLD, new Color(211, 84, 0));
                case LIMITED -> new Font(Font.HELVETICA, 12, Font.BOLD, new Color(243, 156, 18));
                case MINIMAL -> PASS_FONT;
            };

            Paragraph riskPara = new Paragraph();
            riskPara.add(new Chunk("Risk Tier: ", BOLD_FONT));
            riskPara.add(new Chunk(riskLabel, riskFont));
            riskPara.setSpacingAfter(8);
            document.add(riskPara);

            if (report.getRiskClassificationReasoning() != null) {
                Paragraph reasoning = new Paragraph(report.getRiskClassificationReasoning(), NORMAL_FONT);
                reasoning.setSpacingAfter(15);
                document.add(reasoning);
            }

            // --- Fairness Assessment Section ---
            document.add(createSectionHeading("3. Fairness Assessment"));

            if (report.getComputedDisparateImpactRatio() != null) {
                PdfPTable fairnessTable = new PdfPTable(2);
                fairnessTable.setWidthPercentage(100);
                fairnessTable.setWidths(new float[]{50, 50});
                fairnessTable.setSpacingAfter(10);

                addTableRow(fairnessTable, "Disparate Impact Ratio", String.format("%.4f", report.getComputedDisparateImpactRatio()));
                addTableRow(fairnessTable, "80% Rule (DI >= 0.8)", Boolean.TRUE.equals(report.getPassesDisparateImpactTest()) ? "PASS" : "FAIL");
                addTableRow(fairnessTable, "Selection Rate (Minority)", model.getSelectionRateMinority() != null ? String.format("%.2f", model.getSelectionRateMinority()) : "N/A");
                addTableRow(fairnessTable, "Selection Rate (Majority)", model.getSelectionRateMajority() != null ? String.format("%.2f", model.getSelectionRateMajority()) : "N/A");

                document.add(fairnessTable);
            }

            if (report.getFairnessSummary() != null) {
                Paragraph fairnessPara = new Paragraph(report.getFairnessSummary(), NORMAL_FONT);
                fairnessPara.setSpacingAfter(15);
                document.add(fairnessPara);
            }

            // --- Compliance Score Section ---
            document.add(createSectionHeading("4. Compliance Score"));

            if (report.getComplianceScore() != null) {
                int score = report.getComplianceScore();
                Font scoreFont;
                if (score >= 70) {
                    scoreFont = PASS_FONT;
                } else if (score >= 40) {
                    scoreFont = new Font(Font.HELVETICA, 20, Font.BOLD, new Color(243, 156, 18));
                } else {
                    scoreFont = new Font(Font.HELVETICA, 20, Font.BOLD, new Color(192, 57, 43));
                }

                Paragraph scorePara = new Paragraph();
                scorePara.add(new Chunk(score + " / 100", scoreFont));
                scorePara.setSpacingAfter(10);
                document.add(scorePara);
            }

            // --- Overall Summary Section ---
            document.add(createSectionHeading("5. Overall Summary"));

            if (report.getOverallSummary() != null) {
                Paragraph summaryPara = new Paragraph(report.getOverallSummary(), NORMAL_FONT);
                summaryPara.setSpacingAfter(20);
                document.add(summaryPara);
            }

            // --- Footer ---
            Paragraph footer = new Paragraph(
                    "Report generated by EU AI Act Compliance Auditor | github.com/chiragvajpayee",
                    new Font(Font.HELVETICA, 9, Font.ITALIC, Color.GRAY));
            footer.setAlignment(Element.ALIGN_CENTER);
            footer.setSpacingBefore(30);
            document.add(footer);

            document.close();

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF report: " + e.getMessage(), e);
        }

        return outputStream.toByteArray();
    }

    // Helper: creates a styled section heading
    private Paragraph createSectionHeading(String text) {
        Paragraph heading = new Paragraph(text, HEADING_FONT);
        heading.setSpacingBefore(10);
        heading.setSpacingAfter(8);
        return heading;
    }

    // Helper: adds a key-value row to a table
    private void addTableRow(PdfPTable table, String key, String value) {
        PdfPCell keyCell = new PdfPCell(new Phrase(key, BOLD_FONT));
        keyCell.setPadding(6);
        keyCell.setBackgroundColor(new Color(240, 240, 240));
        keyCell.setBorderColor(new Color(200, 200, 200));

        PdfPCell valueCell = new PdfPCell(new Phrase(value, NORMAL_FONT));
        valueCell.setPadding(6);
        valueCell.setBorderColor(new Color(200, 200, 200));

        table.addCell(keyCell);
        table.addCell(valueCell);
    }
}