package com.banking.risk.service;

import com.banking.risk.dto.CreateTransactionRequest;
import com.banking.risk.entity.Account;
import com.banking.risk.entity.Customer;
import com.banking.risk.entity.Transaction;
import com.banking.risk.repository.AccountRepository;
import com.banking.risk.repository.CustomerRepository;
import com.banking.risk.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository,
            CustomerRepository customerRepository) {

        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Optional<Transaction> getTransactionById(Integer transactionId) {
        return transactionRepository.findById(transactionId);
    }

    public Transaction createTransaction(CreateTransactionRequest request) {

        // 1. Find the account
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Account not found: " + request.getAccountId()
                        )
                );

        // 2. Find the customer who owns the account
        Customer customer = customerRepository.findById(account.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found: " + account.getCustomerId()
                        )
                );

        // 3. Check customer status
        if (!"ACTIVE".equalsIgnoreCase(customer.getCustomerStatus())) {
            throw new RuntimeException(
                    "Transaction not allowed. Customer status is: "
                            + customer.getCustomerStatus()
            );
        }

        // 4. Check account status
        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new RuntimeException(
                    "Transaction not allowed. Account status is: "
                            + account.getAccountStatus()
            );
        }

        // 5. Create transaction
        Transaction transaction = new Transaction();

        transaction.setAccountId(request.getAccountId());
        transaction.setTransactionType(request.getTransactionType());
        transaction.setAmount(request.getAmount());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setTransactionStatus(request.getTransactionStatus());
        transaction.setMerchantName(request.getMerchantName());
        transaction.setLocation(request.getLocation());
        transaction.setChannel(request.getChannel());
        transaction.setCurrency(request.getCurrency());
        transaction.setCreditDebit(request.getCreditDebit());
        transaction.setAmountLcy(request.getAmountLcy());
        transaction.setProduct(request.getProduct());
        transaction.setCounterparty(request.getCounterparty());
        transaction.setCounterpartyGeo(request.getCounterpartyGeo());

        return transactionRepository.save(transaction);
    }
}