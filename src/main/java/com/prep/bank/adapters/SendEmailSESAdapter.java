package com.prep.bank.adapters;

import org.springframework.stereotype.Component;

@Component("SES_ADAPTER")
public class SendEmailSESAdapter implements SendEmail {
    @Override
    public void sendEmail(String to, String subject, String body) {
        System.out.println("SES - Sending email to: " + to);
    }
}
