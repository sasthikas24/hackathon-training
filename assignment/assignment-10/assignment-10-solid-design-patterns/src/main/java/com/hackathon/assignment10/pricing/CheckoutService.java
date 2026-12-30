package com.hackathon.assignment10.pricing;

public class CheckoutService {
    private final DiscountStrategy discountStrategy;

    public CheckoutService(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateTotal(double amount) {
        return discountStrategy.apply(amount);
    }
}
