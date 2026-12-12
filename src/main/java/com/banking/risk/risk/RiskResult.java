package com.banking.risk.risk;

import java.util.List;

public class RiskResult {

    private double score;
    private String riskLevel;
    private List<String> reasons;

    public RiskResult(double score, String riskLevel, List<String> reasons) {
        this.score = score;
        this.riskLevel = riskLevel;
        this.reasons = reasons;
    }

    public double getScore() {
        return score;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public List<String> getReasons() {
        return reasons;
    }
}