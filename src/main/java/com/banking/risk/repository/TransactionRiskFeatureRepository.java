package com.banking.risk.repository;

import com.banking.risk.entity.TransactionRiskFeature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionRiskFeatureRepository
        extends JpaRepository<TransactionRiskFeature, Integer> {

    Optional<TransactionRiskFeature> findByTransactionId(Integer transactionId);
}