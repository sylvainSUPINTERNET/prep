package com.prep.bank.strategies;

import com.prep.bank.commands.NotificationCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("PUSH_NOTIFICATION")
public class PushNotificationStrategy implements NotificationStrategy {

    private static final Logger LOGGER = LoggerFactory.getLogger(PushNotificationStrategy.class);

    @Override
    public void send(NotificationCommand command) {
        LOGGER.info("Sending push notification to {}", command.destination());
    }
}
