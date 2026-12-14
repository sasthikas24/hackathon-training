package com.hcl.notification.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.hcl.notification.sender.NotificationSender;

@Service
public class NotificationService {

    private final NotificationSender notificationSender;
    private final NotificationRepository notificationRepository;

    // Constructor injection
    public NotificationService(
            @Qualifier("smsNotificationSender")
            NotificationSender notificationSender,
            NotificationRepository notificationRepository) {

        this.notificationSender = notificationSender;
        this.notificationRepository = notificationRepository;
    }

    public void notifyUser() {

        notificationSender.send();

        notificationRepository.saveNotification(
                "Welcome! Your notification was sent."
        );
    }
}