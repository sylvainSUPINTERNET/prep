package com.prep.bank.strategies;

import com.prep.bank.adapters.SendEmail;
import com.prep.bank.commands.NotificationCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("EMAIL")
public class EmailNotificationStrategy implements NotificationStrategy {

    final SendEmail sendEmail;

    private static final Logger LOGGER = LoggerFactory.getLogger(EmailNotificationStrategy.class);

    public EmailNotificationStrategy(@Qualifier("SES_ADAPTER") SendEmail sendEmail) {
        this.sendEmail = sendEmail;
    }

    @Override
    public void send(NotificationCommand command) {
        LOGGER.info("Sending email notification to {}", command.destination());
        sendEmail.sendEmail(command.destination(), "my sub", "body");
    }
}
