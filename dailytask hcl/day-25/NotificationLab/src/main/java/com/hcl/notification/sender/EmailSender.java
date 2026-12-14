
package com.hcl.notification.sender;

import org.springframework.stereotype.Component;

@Component
public class EmailSender {

    public void send() {
        System.out.println("Sending Email Notification");
    }
}
