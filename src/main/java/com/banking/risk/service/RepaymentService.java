package com.banking.risk.service;

import com.banking.risk.entity.Repayment;
import com.banking.risk.repository.RepaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RepaymentService {

    private final RepaymentRepository repaymentRepository;

    public RepaymentService(RepaymentRepository repaymentRepository) {
        this.repaymentRepository = repaymentRepository;
    }

    public List<Repayment> getAllRepayments() {
        return repaymentRepository.findAll();
    }

    public Optional<Repayment> getRepaymentById(Integer repaymentId) {
        return repaymentRepository.findById(repaymentId);
    }
}