package com.phoenix.store;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class StripePaymentService implements PaymentServices{

    @Override
    public void processPayment(double amount) {
        System.out.println("Stripe Payment");
        System.out.println("Amount: "+amount);
    }
}

