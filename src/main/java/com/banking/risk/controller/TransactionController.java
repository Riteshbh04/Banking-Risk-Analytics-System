package com.banking.risk.controller;

import com.banking.risk.dto.CreateTransactionRequest;
import com.banking.risk.entity.Transaction;
import com.banking.risk.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    @GetMapping("/{transactionId}")
    public Transaction getTransactionById(
            @PathVariable Integer transactionId) {

        return transactionService.getTransactionById(transactionId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Transaction not found: " + transactionId));
    }

    @PostMapping
    public Transaction createTransaction(
            @RequestBody CreateTransactionRequest request) {

        return transactionService.createTransaction(request);
    }
}