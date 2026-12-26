package com.prep.bank.exceptions;

import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
//
//    @ExceptionHandler(InsufficientBalanceException.class)
//    public ResponseEntity<String> handleTooManyNotifications(InsufficientBalanceException ex) {
//
//        return ResponseEntity
//                .status(HttpStatus.TOO_MANY_REQUESTS)
//                .body("Too many notifications sent. Please try again later.");
//    }

    // rate limiter exception handler
    @ExceptionHandler(RequestNotPermitted.class)
    public ResponseEntity<String> handleRateLimiter(RequestNotPermitted ex) {

        return ResponseEntity
                .status(HttpStatus.TOO_MANY_REQUESTS)
                .body("Too many requests (rate limit exceeded). Please try again later.");
    }



}
