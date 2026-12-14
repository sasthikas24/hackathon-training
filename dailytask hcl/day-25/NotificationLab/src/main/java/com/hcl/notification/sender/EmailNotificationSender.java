package com.hcl.notification.sender;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailNotificationSender implements NotificationSender {

    @Override
    public void send() {
        System.out.println("Sending Email Notification");
    }
}