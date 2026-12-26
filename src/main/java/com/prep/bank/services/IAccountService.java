package com.prep.bank.services;

import com.prep.bank.entities.Account;

import java.util.UUID;

public interface IAccountService {
    Account createAccount();
    void refundAccount(Long accountId, java.math.BigDecimal amount);
    void transferFunds(Long fromAccountId, Long toAccountId, java.math.BigDecimal amount, UUID idempotencyKey);
    void deleteAll();
}
