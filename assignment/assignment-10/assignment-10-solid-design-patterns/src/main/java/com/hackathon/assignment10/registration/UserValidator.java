package com.hackathon.assignment10.registration;

public class UserValidator {
    public void validate(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User is required");
        }
        if (user.name() == null || user.name().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (user.email() == null || !user.email().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("A valid email is required");
        }
    }
}
