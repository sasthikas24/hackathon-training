package com.hcl.notification.sender;

import org.springframework.stereotype.Component;

@Component
public class SmsNotificationSender implements NotificationSender {

    @Override
    public void send() {
        System.out.println("Sending SMS Notification");
    }
}