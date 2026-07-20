package com.chirag.aiauditor.service;

import com.chirag.aiauditor.enums.RiskTier;
import com.chirag.aiauditor.enums.UseCaseDomain;
import org.springframework.stereotype.Service;

@Service
public class RiskClassifier {

    public RiskTier classifyRisk(UseCaseDomain domain) {
        switch (domain) {
            case SOCIAL_SCORING:
            case REAL_TIME_BIOMETRIC_ID:
            case SUBLIMINAL_MANIPULATION:
            case EXPLOITATION_VULNERABLE:
                return RiskTier.UNACCEPTABLE;

            case BIOMETRIC_IDENTIFICATION:
            case CRITICAL_INFRASTRUCTURE:
            case EDUCATION_TRAINING:
            case EMPLOYMENT_HR:
            case ESSENTIAL_SERVICES:
            case LAW_ENFORCEMENT:
            case MIGRATION_ASYLUM:
            case JUSTICE_DEMOCRACY:
            case CREDIT_SCORING:
            case INSURANCE_PRICING:
                return RiskTier.HIGH;

            case CHATBOT:
            case EMOTION_RECOGNITION:
            case DEEPFAKE_GENERATION:
            case CONTENT_RECOMMENDATION:
                return RiskTier.LIMITED;

            default:
                return RiskTier.MINIMAL;
        }
    }
}