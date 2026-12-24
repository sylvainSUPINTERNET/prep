package com.prep.bank.services;

import com.prep.bank.entities.Account;
import com.prep.bank.entities.Action;
import com.prep.bank.entities.Status;
import com.prep.bank.repositories.AccountRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class AccountServiceTest {
    private final AccountRepository repository = mock(AccountRepository.class);
    private final IEventService eventService = mock(IEventService.class);
    private final AccountService service = new AccountService(repository, eventService);

    @Test
    void refundCreditsAccountAndRecordsEvent() {
        Account account = new Account();
        account.setBalance(new BigDecimal("1500.00"));
        BigDecimal amount = new BigDecimal("80000");
        when(repository.findAllByIdsAndLock(List.of(9L))).thenReturn(List.of(account));

        service.refundAccount(9L, amount);

        assertEquals(new BigDecimal("81500.00"), account.getBalance());
        verify(repository).save(account);
        verify(eventService).logEvent(eq(amount), eq(Action.CREDIT), any(UUID.class),
                eq(account), eq(Status.COMPLETED));
    }

    @Test
    void refundRejectsNonPositiveAmounts() {
        assertThrows(IllegalArgumentException.class, () -> service.refundAccount(9L, BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> service.refundAccount(9L, BigDecimal.ONE.negate()));
        verifyNoInteractions(repository, eventService);
    }

    @Test
    void refundRejectsMissingAccount() {
        when(repository.findAllByIdsAndLock(List.of(9L))).thenReturn(List.of());

        assertThrows(IllegalArgumentException.class, () -> service.refundAccount(9L, BigDecimal.ONE));
        verifyNoInteractions(eventService);
    }
}
