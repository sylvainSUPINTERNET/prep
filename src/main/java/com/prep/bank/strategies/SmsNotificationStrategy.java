package com.prep.bank.strategies;

import com.prep.bank.commands.NotificationCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("SMS")
public class SmsNotificationStrategy implements NotificationStrategy {

    private static final Logger LOGGER = LoggerFactory.getLogger(SmsNotificationStrategy.class);

    @Override
    public void send(NotificationCommand command) {
        LOGGER.info("Sending SMS notification to {}", command.destination());
    }
}
