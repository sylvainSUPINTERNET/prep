package com.prep.bank.adapters;

import org.springframework.stereotype.Component;

@Component("TWILIO_ADAPTER")
public class SendEmailTwilioAdapter implements SendEmail {
    @Override
    public void sendEmail(String to, String subject, String body) {
        System.out.println("TWILIO Sending email to: " + to);
    }
}
