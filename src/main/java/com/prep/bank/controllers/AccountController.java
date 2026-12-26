package com.prep.bank.controllers;

import com.prep.bank.entities.Account;
import com.prep.bank.facades.TransferFacade;
import com.prep.bank.services.IAccountService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final IAccountService accountService;
    private final TransferFacade transferFacade;

    public AccountController(IAccountService accountService, TransferFacade transferFacade) {
        this.accountService = accountService;
        this.transferFacade = transferFacade;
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
                              @PathVariable BigDecimal amount,
                              @RequestHeader("Idempotency-Key") UUID idempotencyKey) {
        transferFacade.execute(fromAccountId, toAccountId, amount, idempotencyKey);
    }
}
