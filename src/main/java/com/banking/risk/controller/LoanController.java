package com.banking.risk.controller;

import com.banking.risk.entity.Loan;
import com.banking.risk.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public List<Loan> getAllLoans() {
        return loanService.getAllLoans();
    }

    @GetMapping("/{loanId}")
    public Loan getLoanById(@PathVariable Integer loanId) {
        return loanService.getLoanById(loanId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Loan not found: " + loanId));
    }
}