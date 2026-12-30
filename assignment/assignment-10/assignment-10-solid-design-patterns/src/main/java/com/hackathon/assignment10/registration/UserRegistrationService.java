package com.hackathon.assignment10.registration;

public class UserRegistrationService {
    private final UserValidator validator;
    private final UserRepository repository;
    private final EmailSender emailSender;

    public UserRegistrationService(
            UserValidator validator,
            UserRepository repository,
            EmailSender emailSender) {
        this.validator = validator;
        this.repository = repository;
        this.emailSender = emailSender;
    }

    public void register(User user) {
        validator.validate(user);
        repository.save(user);
        emailSender.sendWelcomeEmail(user.email());
    }
}
