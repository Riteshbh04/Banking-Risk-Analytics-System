package com.banking.risk.controller;

import com.banking.risk.entity.Account;
import com.banking.risk.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/{accountId}")
    public Account getAccountById(@PathVariable Integer accountId) {
        return accountService.getAccountById(accountId)
                .orElseThrow(() ->
                        new RuntimeException("Account not found: " + accountId));
    }
}