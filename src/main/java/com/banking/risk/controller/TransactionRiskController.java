package com.banking.risk.controller;

import com.banking.risk.dto.TransactionRiskListResponse;
import com.banking.risk.dto.TransactionRiskResponse;
import com.banking.risk.dto.TransactionRiskSummaryResponse;
import com.banking.risk.service.TransactionRiskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionRiskController {

    private final TransactionRiskService transactionRiskService;

    public TransactionRiskController(
            TransactionRiskService transactionRiskService) {

        this.transactionRiskService = transactionRiskService;
    }


    // =========================================================
    // RISK OF ONE TRANSACTION
    // =========================================================

    @GetMapping("/{transactionId}/risk")
    public TransactionRiskResponse getTransactionRisk(
            @PathVariable Integer transactionId) {

        return transactionRiskService
                .calculateTransactionRisk(transactionId);
    }


    // =========================================================
    // OVERALL RISK SUMMARY
    // =========================================================

    @GetMapping("/risk-summary")
    public TransactionRiskSummaryResponse
    getTransactionRiskSummary() {

        return transactionRiskService
                .getTransactionRiskSummary();
    }


    // =========================================================
    // DETAILED RISK INFORMATION
    // =========================================================

    @GetMapping("/risk-details")
    public List<TransactionRiskListResponse>
    getAllTransactionRiskDetails() {

        return transactionRiskService
                .getAllTransactionRiskDetails();
    }
}