package com.prep.bank.dto;

public record Exo2Payload(
        NotificationProvider notificationProvider,
        String message,
        String phoneNumber) {
}
