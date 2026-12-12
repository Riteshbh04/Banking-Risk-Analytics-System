package com.banking.risk.risk;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class RiskEngine {

    private static final int MAX_RAW_SCORE = 80;

    public RiskResult calculateRisk(
            BigDecimal amountLcy,
            String transactionStatus,
            int customerTransactionCount,
            String icBusinessRisk,
            String cpBusinessRisk,
            String icGeoRisk,
            String cpGeoRisk,
            String productRisk,
            String tranTypeRisk,
            String wlIc,
            String wlCp) {

        int rawScore = 0;
        List<String> reasons = new ArrayList<>();

        // Rule 1: High-value transaction
        if (amountLcy != null && amountLcy.compareTo(new BigDecimal("50000")) > 0) {
            rawScore += 20;
            reasons.add("High-value transaction");
        }

        // Rule 2: Failed transaction
        if (transactionStatus != null
                && !"SUCCESS".equalsIgnoreCase(transactionStatus)) {
            rawScore += 15;
            reasons.add("Failed or unsuccessful transaction");
        }

        // Rule 3: Transaction frequency
        if (customerTransactionCount >= 20) {
            rawScore += 15;
            reasons.add("Very high transaction frequency");
        } else if (customerTransactionCount >= 15) {
            rawScore += 10;
            reasons.add("High transaction frequency");
        } else if (customerTransactionCount >= 10) {
            rawScore += 5;
            reasons.add("Elevated transaction frequency");
        }

        // Rule 4: High-risk indicator
        if (isHighRisk(icBusinessRisk)
                || isHighRisk(cpBusinessRisk)
                || isHighRisk(icGeoRisk)
                || isHighRisk(cpGeoRisk)
                || isHighRisk(productRisk)
                || isHighRisk(tranTypeRisk)) {

            rawScore += 10;
            reasons.add("High-risk transaction indicator");
        }

        // Rule 5: Watchlist
        if ("Y".equalsIgnoreCase(wlIc)
                || "Y".equalsIgnoreCase(wlCp)) {

            rawScore += 20;
            reasons.add("Watchlist match");
        }

        // Normalize raw score to 0–100
        double score = (rawScore * 100.0) / MAX_RAW_SCORE;

        // Risk level
        String riskLevel;

        if (score >= 60) {
            riskLevel = "HIGH";
        } else if (score >= 30) {
            riskLevel = "MEDIUM";
        } else {
            riskLevel = "LOW";
        }

        return new RiskResult(
                Math.round(score * 100.0) / 100.0,
                riskLevel,
                reasons
        );
    }

    private boolean isHighRisk(String riskValue) {
        return "HR".equalsIgnoreCase(riskValue);
    }
}