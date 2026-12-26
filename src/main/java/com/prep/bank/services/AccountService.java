package com.prep.bank.services;

import com.prep.bank.entities.Account;
import com.prep.bank.entities.Action;
import com.prep.bank.entities.Status;
import com.prep.bank.repositories.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService implements IAccountService {

    private final AccountRepository accountRepository;
    private final IEventService eventService;

    public AccountService(AccountRepository accountRepository, IEventService eventService) {
        this.accountRepository = accountRepository;
        this.eventService = eventService;
    }



    @Override
    public Account createAccount() {
        Account account = new Account();
        account.setOwner(java.util.UUID.randomUUID());
        account.setBalance(new BigDecimal("1500.00"));
        return accountRepository.save(account);
    }

    @Override
    @Transactional
    public void refundAccount(Long accountId, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Refund amount must be positive");
        }

        Account account = accountRepository.findAllByIdsAndLock(List.of(accountId)).stream()
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
        eventService.logEvent(amount, Action.CREDIT, UUID.randomUUID(), account, Status.COMPLETED);
    }

    @Override
    @Transactional
    public void transferFunds(Long fromAccountId, Long toAccountId, BigDecimal amount, UUID idempotencyKey) {
        if ( fromAccountId.equals(toAccountId) ) {
            throw new IllegalArgumentException("Cannot transfer funds to the same account");
        }

        // Create deadlock if user A send to user B and user B send to user A at the same time !
        //Account fromAccount = accountRepository.findByIdAndLock(fromAccountId);
        //Account toAccount = accountRepository.findByIdAndLock(toAccountId);
        // To avoid that, use a pre-defined order to lock the accounts, for example by account ID value ( lowest first)
        // Or just create on query that retrieves both accounts and locks them in one go, but that would require a custom query.
        List<Account> accounts = accountRepository.findAllByIdsAndLock(java.util.List.of(fromAccountId, toAccountId));
        Account fromAccount = accounts.stream().filter(a -> a.getId().equals(fromAccountId)).findFirst().orElseThrow(() -> new IllegalArgumentException("From account not found"));
        Account toAccount = accounts.stream().filter(a -> a.getId().equals(toAccountId)).findFirst().orElseThrow(() -> new IllegalArgumentException("To account not found"));

        if ( fromAccount.getId().equals(toAccount.getId())) {
            throw new IllegalArgumentException("Cannot transfer funds to the same account");
        }
        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient funds in from account");
        }
        if ( amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        UUID eventId = java.util.UUID.randomUUID();
        eventService.logEvent(
                amount,
                Action.DEBIT,
                eventId,
                fromAccount,
                Status.COMPLETED);
        eventService.logEvent(
                amount,
                Action.CREDIT,
                eventId,
                toAccount,
                Status.COMPLETED);
    }

    @Override
    public void deleteAll() {
        accountRepository.deleteAll();
    }
}
