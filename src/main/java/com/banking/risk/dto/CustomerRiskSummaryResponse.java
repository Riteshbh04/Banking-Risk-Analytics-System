package com.banking.risk.dto;

public class CustomerRiskSummaryResponse {

    private Integer customerId;
    private String customerName;
    private int transactionCount;
    private int lowRiskTransactions;
    private int mediumRiskTransactions;
    private int highRiskTransactions;
    private double averageRiskScore;
    private double highestRiskScore;

    public CustomerRiskSummaryResponse(
            Integer customerId,
            String customerName,
            int transactionCount,
            int lowRiskTransactions,
            int mediumRiskTransactions,
            int highRiskTransactions,
            double averageRiskScore,
            double highestRiskScore) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.transactionCount = transactionCount;
        this.lowRiskTransactions = lowRiskTransactions;
        this.mediumRiskTransactions = mediumRiskTransactions;
        this.highRiskTransactions = highRiskTransactions;
        this.averageRiskScore = averageRiskScore;
        this.highestRiskScore = highestRiskScore;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getTransactionCount() {
        return transactionCount;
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

    public double getHighestRiskScore() {
        return highestRiskScore;
    }
}