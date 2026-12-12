
package com.banking.risk.risk.service;

import com.banking.risk.service.TransactionRiskService;
import com.banking.risk.dto.TransactionRiskResponse;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TransactionRiskServiceTest {

    @Autowired
    private TransactionRiskService transactionRiskService;

    @Test
    void transaction121ShouldBeMediumRisk() {

        TransactionRiskResponse result =
                transactionRiskService.calculateTransactionRisk(121);

        assertEquals(56.25, result.getRiskScore(), 0.001);
        assertEquals("MEDIUM", result.getRiskLevel());
    }

    @Test
    void transaction198ShouldBeHighRisk() {

        TransactionRiskResponse result =
                transactionRiskService.calculateTransactionRisk(198);

        assertEquals(62.50, result.getRiskScore(), 0.001);
        assertEquals("HIGH", result.getRiskLevel());
    }
}
