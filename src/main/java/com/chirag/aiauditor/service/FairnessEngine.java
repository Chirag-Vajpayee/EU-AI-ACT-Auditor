package com.chirag.aiauditor.service;

import org.springframework.stereotype.Service;

@Service
public class FairnessEngine {
    public double calculateDisparateImpactRatio(double minorityRate, double majorityRate)
    {
        if (majorityRate == 0){
           return 0.0;
    }
        return minorityRate/majorityRate;

    }

    public boolean passesDisparateImpactTest(double disparateImpactRatio ){
        if (disparateImpactRatio < 0.8){
            return false;
        }
        return true;
    }
    public String assessSelectionRateGap(double minorityRate, double majorityRate)
    {
          double gap = 0;
        gap = Math.abs(minorityRate - majorityRate);
        if (gap > 0.2){
            return "SEVERE";
        }
        if (gap >= 0.1){
            return "MODERATE";
        }
     return "LOW";
    }

    public String generateFairnessSummary(Double minorityRate, Double majorityRate,
                                          Double disparateImpactRatio,
                                          Boolean containsSensitiveAttributes) {

        StringBuilder sb = new StringBuilder();

        if (minorityRate != null && majorityRate != null) {

            double ratio = calculateDisparateImpactRatio(minorityRate, majorityRate);
            boolean passes = passesDisparateImpactTest(ratio);
            String gap = assessSelectionRateGap(minorityRate, majorityRate);
            sb.append("Selection rate gap: ").append(gap).append(". ");

            sb.append("Disparate Impact Ratio: ").append(String.format("%.4f", ratio)).append(". ");
            if (passes) {
                sb.append("The model PASSES the 80% rule. ");
            } else {
                sb.append("The model FAILS the 80% rule. ");
            }


        } else if (Boolean.TRUE.equals(containsSensitiveAttributes)) {
            sb.append("WARNING: This model uses sensitive attributes but no fairness metrics were provided. ");
        }

        return sb.toString();
    }

}
