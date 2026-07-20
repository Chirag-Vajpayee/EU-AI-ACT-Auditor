package com.chirag.aiauditor.enums;

public enum RiskTier {
    UNACCEPTABLE("Unacceptable Risk", "Prohibited under EU AI Act Article 5"),
    HIGH("High Risk", "Subject to conformity assessment, registration, and ongoing monitoring"),
    LIMITED("Limited Risk", "Transparency obligations apply"),
    MINIMAL("Minimal Risk", "No specific obligations, voluntary codes of conduct encouraged");

    private final String label;
    private final String description;

    RiskTier(String label, String description) {
        this.label = label;
        this.description = description;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }
}
