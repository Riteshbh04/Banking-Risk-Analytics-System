package com.banking.risk.service;

import com.banking.risk.dto.TransactionRiskListResponse;
import com.banking.risk.dto.TransactionRiskResponse;
import com.banking.risk.dto.TransactionRiskSummaryResponse;
import com.banking.risk.entity.Account;
import com.banking.risk.entity.Transaction;
import com.banking.risk.entity.TransactionRiskFeature;
import com.banking.risk.repository.AccountRepository;
import com.banking.risk.repository.TransactionRepository;
import com.banking.risk.repository.TransactionRiskFeatureRepository;
import com.banking.risk.risk.RiskEngine;
import com.banking.risk.risk.RiskResult;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionRiskService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final TransactionRiskFeatureRepository riskFeatureRepository;
    private final RiskEngine riskEngine;

    public TransactionRiskService(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository,
            TransactionRiskFeatureRepository riskFeatureRepository,
            RiskEngine riskEngine) {

        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.riskFeatureRepository = riskFeatureRepository;
        this.riskEngine = riskEngine;
    }


    // =========================================================
    // RISK OF ONE TRANSACTION
    // =========================================================

    public TransactionRiskResponse calculateTransactionRisk(
            Integer transactionId) {

        Transaction transaction =
                transactionRepository.findById(transactionId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Transaction not found: "
                                                + transactionId
                                )
                        );


        Account account =
                accountRepository.findById(
                        transaction.getAccountId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Account not found for transaction: "
                                        + transactionId
                        )
                );


        TransactionRiskFeature features =
                riskFeatureRepository.findByTransactionId(
                        transactionId
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Risk features not found for transaction: "
                                        + transactionId
                        )
                );


        int customerTransactionCount =
                transactionRepository.countTransactionsByCustomerId(
                        account.getCustomerId()
                );


        RiskResult riskResult =
                calculateRiskForTransaction(
                        transaction,
                        features,
                        customerTransactionCount
                );


        return new TransactionRiskResponse(
                transaction.getTransactionId(),
                transaction.getTransactionType(),
                transaction.getAmount(),
                transaction.getCurrency(),
                transaction.getTransactionStatus(),
                transaction.getTransactionDate(),
                riskResult.getScore(),
                riskResult.getRiskLevel(),
                riskResult.getReasons()
        );
    }


    // =========================================================
    // OVERALL RISK SUMMARY
    // =========================================================

    public TransactionRiskSummaryResponse
    getTransactionRiskSummary() {

        /*
         * Only transactions having risk features
         * are included in the risk summary.
         */
        List<Transaction> transactions =
                transactionRepository
                        .findTransactionsWithRiskFeatures();


        int lowRisk = 0;
        int mediumRisk = 0;
        int highRisk = 0;

        double totalScore = 0;


        for (Transaction transaction : transactions) {

            Account account =
                    accountRepository.findById(
                            transaction.getAccountId()
                    ).orElseThrow(() ->
                            new RuntimeException(
                                    "Account not found for transaction: "
                                            + transaction.getTransactionId()
                            )
                    );


            TransactionRiskFeature features =
                    riskFeatureRepository.findByTransactionId(
                            transaction.getTransactionId()
                    ).orElseThrow(() ->
                            new RuntimeException(
                                    "Risk features not found for transaction: "
                                            + transaction.getTransactionId()
                            )
                    );


            int customerTransactionCount =
                    transactionRepository
                            .countTransactionsByCustomerId(
                                    account.getCustomerId()
                            );


            RiskResult riskResult =
                    calculateRiskForTransaction(
                            transaction,
                            features,
                            customerTransactionCount
                    );


            totalScore += riskResult.getScore();


            switch (riskResult.getRiskLevel()) {

                case "HIGH" ->
                        highRisk++;

                case "MEDIUM" ->
                        mediumRisk++;

                default ->
                        lowRisk++;
            }
        }


        double averageRiskScore =
                transactions.isEmpty()
                        ? 0
                        : totalScore / transactions.size();


        return new TransactionRiskSummaryResponse(
                transactions.size(),
                lowRisk,
                mediumRisk,
                highRisk,
                Math.round(
                        averageRiskScore * 100.0
                ) / 100.0
        );
    }


    // =========================================================
    // DETAILED RISK INFORMATION FOR ALL TRANSACTIONS
    // =========================================================

    public List<TransactionRiskListResponse>
    getAllTransactionRiskDetails() {

        /*
         * Get only the 500 transactions that have
         * corresponding risk-feature records.
         */
        List<Transaction> transactions =
                transactionRepository
                        .findTransactionsWithRiskFeatures();


        List<TransactionRiskListResponse> results =
                new ArrayList<>();


        for (Transaction transaction : transactions) {

            Account account =
                    accountRepository.findById(
                            transaction.getAccountId()
                    ).orElseThrow(() ->
                            new RuntimeException(
                                    "Account not found for transaction: "
                                            + transaction.getTransactionId()
                            )
                    );


            TransactionRiskFeature features =
                    riskFeatureRepository.findByTransactionId(
                            transaction.getTransactionId()
                    ).orElseThrow(() ->
                            new RuntimeException(
                                    "Risk features not found for transaction: "
                                            + transaction.getTransactionId()
                            )
                    );


            int customerTransactionCount =
                    transactionRepository
                            .countTransactionsByCustomerId(
                                    account.getCustomerId()
                            );


            RiskResult riskResult =
                    calculateRiskForTransaction(
                            transaction,
                            features,
                            customerTransactionCount
                    );


            results.add(
                    new TransactionRiskListResponse(
                            transaction.getTransactionId(),
                            transaction.getTransactionType(),
                            transaction.getAmount(),
                            transaction.getCurrency(),
                            transaction.getTransactionDate(),
                            riskResult.getScore(),
                            riskResult.getRiskLevel(),
                            riskResult.getReasons()
                    )
            );
        }


        return results;
    }


    // =========================================================
    // COMMON RISK CALCULATION
    // =========================================================

    private RiskResult calculateRiskForTransaction(
            Transaction transaction,
            TransactionRiskFeature features,
            int customerTransactionCount) {

        return riskEngine.calculateRisk(

                transaction.getAmountLcy(),

                transaction.getTransactionStatus(),

                customerTransactionCount,

                features.getIcBusinessRisk(),

                features.getCpBusinessRisk(),

                features.getIcGeoRisk(),

                features.getCpGeoRisk(),

                features.getProductRisk(),

                features.getTranTypeRisk(),

                features.getWlIc(),

                features.getWlCp()
        );
    }
}