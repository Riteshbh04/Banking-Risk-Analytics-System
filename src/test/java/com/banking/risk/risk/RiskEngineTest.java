package com.banking.risk.risk;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class RiskEngineTest {

    private final RiskEngine riskEngine = new RiskEngine();

    @Test
    void transaction121ShouldBeMediumRisk() {

        RiskResult result = riskEngine.calculateRisk(
                new BigDecimal("90900.46"), // amountLcy
                "SUCCESS",                   // status
                20,                          // transaction frequency
                "LR",                        // IC business risk
                "LR",                        // CP business risk
                "LR",                        // IC geo risk
                "LR",                        // CP geo risk
                "LR",                        // product risk
                "HR",                        // transaction type risk
                "N",                         // IC watchlist
                "N"                          // CP watchlist
        );

        assertEquals(56.25, result.getScore());
        assertEquals("MEDIUM", result.getRiskLevel());
    }

    @Test
    void transaction198ShouldBeHighRisk() {

        RiskResult result = riskEngine.calculateRisk(
                new BigDecimal("92746.96"), // amountLcy
                "SUCCESS",                  // status
                9,                          // transaction frequency
                "LR",                       // IC business risk
                "LR",                       // CP business risk
                "LR",                       // IC geo risk
                "LR",                       // CP geo risk
                "HR",                       // product risk
                "LR",                       // transaction type risk
                "Y",                        // IC watchlist
                "N"                         // CP watchlist
        );

        assertEquals(62.50, result.getScore());
        assertEquals("HIGH", result.getRiskLevel());
    }
}