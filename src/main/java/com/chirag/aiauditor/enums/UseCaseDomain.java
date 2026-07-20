package com.chirag.aiauditor.enums;

public enum UseCaseDomain {

    // Unacceptable risk domains (Article 5 prohibitions)
    SOCIAL_SCORING("Social scoring by public authorities"),
    REAL_TIME_BIOMETRIC_ID("Real-time remote biometric identification in public spaces"),
    SUBLIMINAL_MANIPULATION("Subliminal manipulation causing harm"),
    EXPLOITATION_VULNERABLE("Exploitation of vulnerabilities of specific groups"),

    // High risk domains (Annex III)
    BIOMETRIC_IDENTIFICATION("Biometric identification and categorisation"),
    CRITICAL_INFRASTRUCTURE("Management of critical infrastructure"),
    EDUCATION_TRAINING("Access to education and vocational training"),
    EMPLOYMENT_HR("Employment, worker management, and recruitment"),
    ESSENTIAL_SERVICES("Access to essential private and public services"),
    LAW_ENFORCEMENT("Law enforcement"),
    MIGRATION_ASYLUM("Migration, asylum, and border control"),
    JUSTICE_DEMOCRACY("Administration of justice and democratic processes"),
    CREDIT_SCORING("Credit scoring and creditworthiness assessment"),
    INSURANCE_PRICING("Insurance risk assessment and pricing"),

    // Limited risk domains
    CHATBOT("Conversational AI / chatbot"),
    EMOTION_RECOGNITION("Emotion recognition system"),
    DEEPFAKE_GENERATION("Deep fake content generation"),
    CONTENT_RECOMMENDATION("Content recommendation system"),

    // Minimal risk domains
    SPAM_FILTER("Spam filtering"),
    GAME_AI("AI in video games"),
    INVENTORY_MANAGEMENT("Inventory optimization"),
    GENERAL_PURPOSE("General purpose / other");

    private final String description;

    UseCaseDomain(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
