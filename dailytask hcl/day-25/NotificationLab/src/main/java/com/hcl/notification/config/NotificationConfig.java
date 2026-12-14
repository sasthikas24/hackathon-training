
package com.hcl.notification.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationConfig {

    @Bean
    public NotificationMessage notificationMessage() {

        return new NotificationMessage(
                "Welcome to Spring Core Concepts!"
        );
    }
}
