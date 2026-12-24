package com.prep.bank.services;

import com.prep.bank.entities.Account;
import com.prep.bank.entities.Action;
import com.prep.bank.entities.Status;

import java.math.BigDecimal;
import java.util.UUID;

public interface IEventService {
    public void logEvent(BigDecimal amount, Action action, UUID eventId, Account account, Status status);
}
