package com.phoenix.store;

/**
 * this is to demonstrate the open close principle
 * using dependency injection
 */

public interface PaymentServices {
    public void processPayment(double amount);
}
