package com.hackathon.assignment10;

import com.hackathon.assignment10.pricing.CheckoutService;
import com.hackathon.assignment10.pricing.FixedDiscountStrategy;
import com.hackathon.assignment10.pricing.PercentageDiscountStrategy;
import com.hackathon.assignment10.registration.EmailSender;
import com.hackathon.assignment10.registration.InMemoryUserRepository;
import com.hackathon.assignment10.registration.User;
import com.hackathon.assignment10.registration.UserRegistrationService;
import com.hackathon.assignment10.registration.UserValidator;

public class Main {
    public static void main(String[] args) {
        EmailSender emailSender = email ->
                System.out.println("Welcome email sent to: " + email);

        UserRegistrationService registrationService = new UserRegistrationService(
                new UserValidator(),
                new InMemoryUserRepository(),
                emailSender
        );

        registrationService.register(new User("Learner", "learner@example.com"));
        System.out.println("Registration successful for: learner@example.com");

        CheckoutService percentageCheckout =
                new CheckoutService(new PercentageDiscountStrategy(10));
        CheckoutService fixedCheckout =
                new CheckoutService(new FixedDiscountStrategy(150));

        System.out.println("Percentage discount total: "
                + percentageCheckout.calculateTotal(1000));
        System.out.println("Fixed discount total: "
                + fixedCheckout.calculateTotal(1000));
    }
}
