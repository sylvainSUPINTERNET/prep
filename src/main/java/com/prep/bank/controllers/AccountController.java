package com.prep.bank.controllers;

import com.prep.bank.entities.Account;
import com.prep.bank.services.IAccountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final IAccountService accountService;

    public AccountController(IAccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/create")
    public Account createAccount() {
        return accountService.createAccount();
    }

    @GetMapping("/delete")
    public void purgeAccounts() {
        accountService.deleteAll();
    }

    @GetMapping("/refund/{accountId}/{amount}")
    public void refundAccount(@PathVariable Long accountId,
                              @PathVariable BigDecimal amount) {
        accountService.refundAccount(accountId, amount);
    }

    @GetMapping("/transfer/{fromAccountId}/{toAccountId}/{amount}")
    public void transferFunds(@PathVariable Long fromAccountId,
                              @PathVariable Long toAccountId,
                              @PathVariable BigDecimal amount) {
        accountService.transferFunds(fromAccountId, toAccountId, amount);
    }
}