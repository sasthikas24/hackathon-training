package com.hackathon.assignment10.registration;

@FunctionalInterface
public interface EmailSender {
    void sendWelcomeEmail(String email);
}
