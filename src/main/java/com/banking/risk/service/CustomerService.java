package com.banking.risk.service;

import com.banking.risk.dto.CustomerRiskSummaryResponse;
import com.banking.risk.entity.Account;
import com.banking.risk.entity.Customer;
import com.banking.risk.entity.Transaction;
import com.banking.risk.entity.TransactionRiskFeature;
import com.banking.risk.repository.AccountRepository;
import com.banking.risk.repository.CustomerRepository;
import com.banking.risk.repository.TransactionRepository;
import com.banking.risk.repository.TransactionRiskFeatureRepository;
import com.banking.risk.risk.RiskEngine;
import com.banking.risk.risk.RiskResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionRiskFeatureRepository riskFeatureRepository;
    private final RiskEngine riskEngine;

    public CustomerService(
            CustomerRepository customerRepository,
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            TransactionRiskFeatureRepository riskFeatureRepository,
            RiskEngine riskEngine) {

        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.riskFeatureRepository = riskFeatureRepository;
        this.riskEngine = riskEngine;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(Integer customerId) {
        return customerRepository.findById(customerId);
    }

    public CustomerRiskSummaryResponse getCustomerRiskSummary(Integer customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found: " + customerId));

        List<Transaction> transactions =
                transactionRepository.findTransactionsByCustomerId(customerId);

        int lowRisk = 0;
        int mediumRisk = 0;
        int highRisk = 0;

        double totalScore = 0;
        double highestScore = 0;

        for (Transaction transaction : transactions) {

            Account account = accountRepository.findById(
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

            int transactionCount =
                    transactionRepository.countTransactionsByCustomerId(
                            account.getCustomerId()
                    );

            RiskResult riskResult = riskEngine.calculateRisk(
                    transaction.getAmountLcy(),
                    transaction.getTransactionStatus(),
                    transactionCount,
                    features.getIcBusinessRisk(),
                    features.getCpBusinessRisk(),
                    features.getIcGeoRisk(),
                    features.getCpGeoRisk(),
                    features.getProductRisk(),
                    features.getTranTypeRisk(),
                    features.getWlIc(),
                    features.getWlCp()
            );

            double score = riskResult.getScore();

            totalScore += score;
            highestScore = Math.max(highestScore, score);

            switch (riskResult.getRiskLevel()) {
                case "HIGH" -> highRisk++;
                case "MEDIUM" -> mediumRisk++;
                default -> lowRisk++;
            }
        }

        double averageScore = transactions.isEmpty()
                ? 0
                : totalScore / transactions.size();

        return new CustomerRiskSummaryResponse(
                customer.getCustomerId(),
                customer.getFullName(),
                transactions.size(),
                lowRisk,
                mediumRisk,
                highRisk,
                Math.round(averageScore * 100.0) / 100.0,
                Math.round(highestScore * 100.0) / 100.0
        );
    }

    // Close a customer relationship
    public Customer closeCustomer(Integer customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found: " + customerId
                        )
                );

        customer.setCustomerStatus("CLOSED");

        return customerRepository.save(customer);
    }

    // Mark a customer as deceased
    public Customer markCustomerDeceased(Integer customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found: " + customerId
                        )
                );

        customer.setCustomerStatus("DECEASED");

        // Close all accounts belonging to the deceased customer
        accountRepository.closeAccountsByCustomerId(customerId);

        return customerRepository.save(customer);
    }
}