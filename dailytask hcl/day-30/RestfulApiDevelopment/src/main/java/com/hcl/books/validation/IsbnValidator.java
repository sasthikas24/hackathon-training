package com.hcl.books.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Locale;

public class IsbnValidator
        implements ConstraintValidator<ValidIsbn, String> {

    @Override
    public boolean isValid(
            String isbn,
            ConstraintValidatorContext context) {

        if (isbn == null || isbn.isBlank()) {
            return true;
        }

        String value = isbn
                .replaceAll("[\\s-]", "")
                .toUpperCase(Locale.ROOT);

        if (value.matches("\\d{13}")) {
            return isValidIsbn13(value);
        }

        if (value.matches("\\d{9}[0-9X]")) {
            return isValidIsbn10(value);
        }

        return false;
    }

    private boolean isValidIsbn13(String isbn) {

        int sum = 0;

        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(isbn.charAt(i));

            sum += digit * (i % 2 == 0 ? 1 : 3);
        }

        int checkDigit = (10 - (sum % 10)) % 10;

        return checkDigit ==
                Character.getNumericValue(isbn.charAt(12));
    }

    private boolean isValidIsbn10(String isbn) {

        int sum = 0;

        for (int i = 0; i < 10; i++) {

            char character = isbn.charAt(i);

            int digit = character == 'X'
                    ? 10
                    : Character.getNumericValue(character);

            sum += digit * (10 - i);
        }

        return sum % 11 == 0;
    }
}
