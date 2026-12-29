package com.prep.bank.facades;

import com.prep.bank.dto.Exo2Payload;
import com.prep.bank.factories.NotificationExo2StrategyFactory;
import org.springframework.stereotype.Component;

@Component
public class NotificationExo2Facade implements INotificationExo2Facade {

    private final NotificationExo2StrategyFactory notificationExo2StrategyFactory;

    public NotificationExo2Facade(NotificationExo2StrategyFactory notificationExo2StrategyFactory) {
        this.notificationExo2StrategyFactory = notificationExo2StrategyFactory;
    }

    @Override
    public void execute(Exo2Payload payload) {
        notificationExo2StrategyFactory.getStrategy(payload.notificationProvider().name()).sendNotification(payload);
    }
}
