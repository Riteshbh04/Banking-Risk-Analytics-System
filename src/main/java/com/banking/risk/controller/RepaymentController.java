package com.banking.risk.controller;

import com.banking.risk.entity.Repayment;
import com.banking.risk.service.RepaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/repayments")
public class RepaymentController {

    private final RepaymentService repaymentService;

    public RepaymentController(RepaymentService repaymentService) {
        this.repaymentService = repaymentService;
    }

    @GetMapping
    public List<Repayment> getAllRepayments() {
        return repaymentService.getAllRepayments();
    }

    @GetMapping("/{repaymentId}")
    public Repayment getRepaymentById(
            @PathVariable Integer repaymentId) {

        return repaymentService.getRepaymentById(repaymentId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Repayment not found: " + repaymentId));
    }
}