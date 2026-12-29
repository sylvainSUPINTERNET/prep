package com.prep.bank.factories;

import com.prep.bank.strategies.Exo2NotificationStrategy;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class NotificationExo2StrategyFactory {

    private final Map<String, Exo2NotificationStrategy> strategies;

    public NotificationExo2StrategyFactory(Map<String, Exo2NotificationStrategy> strategies) {
        this.strategies = Map.copyOf(strategies);
    }

    public Exo2NotificationStrategy getStrategy(String notificationProvider) {
        return strategies.get(notificationProvider);
    }
}
