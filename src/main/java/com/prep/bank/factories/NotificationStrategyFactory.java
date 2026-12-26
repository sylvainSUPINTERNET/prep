package com.prep.bank.factories;

import com.prep.bank.commands.NotificationCommand;
import com.prep.bank.strategies.NotificationStrategy;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class NotificationStrategyFactory {

    private final Map<String, NotificationStrategy> strategies;

    public NotificationStrategyFactory(Map<String, NotificationStrategy> strategies) {
        this.strategies = Map.copyOf(strategies);
    }

    public NotificationStrategy getStrategy(NotificationCommand command) {
        NotificationStrategy strategy = strategies.get(command.channel().name());
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported notification channel: " + command.channel());
        }
        return strategy;
    }
}
