package com.prep.bank.facades;

import com.prep.bank.services.IAccountService;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class TransferFacade {
    private final IAccountService accountService;

    public TransferFacade(IAccountService accountService) {
        this.accountService = accountService;
    }

    //@RateLimiter(name="transferFunds", fallbackMethod = "fallbackTransfer")
    @RateLimiter(name="transferFunds")
    @Bulkhead(name = "transferFunds", type = Bulkhead.Type.SEMAPHORE)
    public void execute(Long fromAccountId, Long toAccountId, BigDecimal amount, UUID idempotencyKey) {
        accountService.transferFunds(fromAccountId, toAccountId, amount, idempotencyKey);
    }


    /*
    public void fallbackTransfer(Long fromAccountId, Long toAccountId, BigDecimal amount, Throwable throwable) {
        System.out.println("fallback transfer, reason: " + throwable.getMessage());
        throw new RuntimeException("Transfer service is currently unavailable. Please try again later.");
    }*/
}
