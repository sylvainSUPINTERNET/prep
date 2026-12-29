package com.prep.bank.services;

import org.springframework.stereotype.Service;

@Service
public class Exo2NotificationSMSService implements IExo2NoitifcationSMSService {

    @Override
    public void sendSMSNotification(String message, String phoneNumber) {
        System.out.println("Sending SMS notification to " + phoneNumber);
    }
}
