package com.prep.bank.strategies;

import com.prep.bank.dto.Exo2Payload;
import com.prep.bank.services.Exo2NotificationSMSService;
import org.springframework.stereotype.Component;

@Component("SMS")
public class Exo2SMSNotificationStrategy implements Exo2NotificationStrategy {

    private final Exo2NotificationSMSService exo2NotificationSMSService;

    public Exo2SMSNotificationStrategy(Exo2NotificationSMSService exo2NotificationSMSService) {
        this.exo2NotificationSMSService = exo2NotificationSMSService;
    }

    @Override
    public void sendNotification(Exo2Payload payload) {
        exo2NotificationSMSService.sendSMSNotification(payload.message(), payload.phoneNumber());
    }
}
