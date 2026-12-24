package com.prep.bank.services;

import com.prep.bank.entities.Account;

public interface IAccountService {
    Account createAccount();
    void refundAccount(Long accountId, java.math.BigDecimal amount);
    void transferFunds(Long fromAccountId, Long toAccountId, java.math.BigDecimal amount);
    void deleteAll();
}
