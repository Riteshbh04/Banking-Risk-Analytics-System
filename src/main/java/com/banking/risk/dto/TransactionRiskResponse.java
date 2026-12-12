package com.banking.risk.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class TransactionRiskResponse {

    private Integer transactionId;
    private String transactionType;
    private BigDecimal amount;
    private String currency;
    private String transactionStatus;
    private LocalDateTime transactionDate;

    private double riskScore;
    private String riskLevel;
    private List<String> reasons;

    public TransactionRiskResponse(
            Integer transactionId,
            String transactionType,
            BigDecimal amount,
            String currency,
            String transactionStatus,
            LocalDateTime transactionDate,
            double riskScore,
            String riskLevel,
            List<String> reasons) {

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.currency = currency;
        this.transactionStatus = transactionStatus;
        this.transactionDate = transactionDate;
        this.riskScore = riskScore;
        this.riskLevel = riskLevel;
        this.reasons = reasons;
    }

    public Integer getTransactionId() {
        return transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getTransactionStatus() {
        return transactionStatus;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public double getRiskScore() {
        return riskScore;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public List<String> getReasons() {
        return reasons;
    }
}