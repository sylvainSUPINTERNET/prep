package com.prep.bank.commands;

import java.util.Objects;

public record NotificationCommand(
        NotificationChannel channel,
        String destination,
        String message
) {
    public NotificationCommand {
        Objects.requireNonNull(channel, "channel must not be null");
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("destination must not be blank");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message must not be blank");
        }
    }
}
