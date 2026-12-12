package com.banking.risk.repository;

import com.banking.risk.entity.Repayment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepaymentRepository extends JpaRepository<Repayment, Integer> {

}