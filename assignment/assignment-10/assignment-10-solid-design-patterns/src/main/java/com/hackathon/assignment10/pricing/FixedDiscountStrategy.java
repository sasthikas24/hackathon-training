package com.hackathon.assignment10.pricing;

public class FixedDiscountStrategy implements DiscountStrategy {
    private final double discount;

    public FixedDiscountStrategy(double discount) {
        if (discount < 0) {
            throw new IllegalArgumentException("Discount cannot be negative");
        }
        this.discount = discount;
    }

    @Override
    public double apply(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        return Math.max(0, amount - discount);
    }
}
