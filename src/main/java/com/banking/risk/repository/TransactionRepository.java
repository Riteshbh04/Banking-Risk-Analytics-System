package com.banking.risk.repository;

import com.banking.risk.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

    @Query(value = """
            SELECT COUNT(t.transaction_id)
            FROM transaction t
            JOIN account a
                ON t.account_id = a.account_id
            WHERE a.customer_id = :customerId
            """, nativeQuery = true)
    int countTransactionsByCustomerId(
            @Param("customerId") Integer customerId
    );


    @Query(value = """
            SELECT t.*
            FROM transaction t
            JOIN account a
                ON t.account_id = a.account_id
            WHERE a.customer_id = :customerId
            ORDER BY t.transaction_id
            """, nativeQuery = true)
    List<Transaction> findTransactionsByCustomerId(
            @Param("customerId") Integer customerId
    );


    @Query(value = """
            SELECT t.*
            FROM transaction t
            JOIN transaction_risk_features trf
                ON t.transaction_id = trf.transaction_id
            ORDER BY t.transaction_id
            """, nativeQuery = true)
    List<Transaction> findTransactionsWithRiskFeatures();
}