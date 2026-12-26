package com.prep.bank.strategies;

import com.prep.bank.commands.NotificationCommand;

public interface NotificationStrategy {
    void send(NotificationCommand command);
}
