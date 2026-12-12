package com.banking.risk.dto;

public class TransactionRiskSummaryResponse {

    private int totalTransactions;
    private int lowRiskTransactions;
    private int mediumRiskTransactions;
    private int highRiskTransactions;
    private double averageRiskScore;

    public TransactionRiskSummaryResponse(
            int totalTransactions,
            int lowRiskTransactions,
            int mediumRiskTransactions,
            int highRiskTransactions,
            double averageRiskScore) {

        this.totalTransactions = totalTransactions;
        this.lowRiskTransactions = lowRiskTransactions;
        this.mediumRiskTransactions = mediumRiskTransactions;
        this.highRiskTransactions = highRiskTransactions;
        this.averageRiskScore = averageRiskScore;
    }

    public int getTotalTransactions() {
        return totalTransactions;
    }

    public int getLowRiskTransactions() {
        return lowRiskTransactions;
    }

    public int getMediumRiskTransactions() {
        return mediumRiskTransactions;
    }

    public int getHighRiskTransactions() {
        return highRiskTransactions;
    }

    public double getAverageRiskScore() {
        return averageRiskScore;
    }
}