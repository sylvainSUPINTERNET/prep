package com.prep.bank.facades;

import com.prep.bank.commands.NotificationCommand;
import com.prep.bank.factories.NotificationStrategyFactory;
import com.prep.bank.strategies.NotificationStrategy;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class NotificationFacade {

    private final NotificationStrategyFactory notificationStrategyFactory;

    public NotificationFacade(NotificationStrategyFactory notificationStrategyFactory) {
        this.notificationStrategyFactory = notificationStrategyFactory;
    }

    public void send(NotificationCommand command) {
        NotificationStrategy strategy = notificationStrategyFactory.getStrategy(command);
        strategy.send(command);
    }
}
