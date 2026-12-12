package com.banking.risk.repository;

import com.banking.risk.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
public interface AccountRepository extends JpaRepository<Account, Integer> {
    @Modifying
    @Transactional
    @Query("""
        UPDATE Account a
        SET a.accountStatus = 'CLOSED'
        WHERE a.customerId = :customerId
        """)
    int closeAccountsByCustomerId(@Param("customerId") Integer customerId);
}