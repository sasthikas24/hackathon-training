package com.hackathon.day35;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String email) {
        super("An employee with this email already exists: " + email);
    }
}
