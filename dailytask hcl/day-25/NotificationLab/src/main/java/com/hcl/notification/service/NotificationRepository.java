package com.hcl.notification.service;

import org.springframework.stereotype.Repository;

@Repository
public class NotificationRepository {

    public void saveNotification(String message) {

        System.out.println(
            "Saving notification to database: " + message
        );
    }
}