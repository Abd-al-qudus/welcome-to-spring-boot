package com.phoenix.store;

import org.springframework.stereotype.Service;

@Service
public class PayPalPaymentService implements PaymentServices{
    @Override
    public void processPayment(double amount){
        System.out.println("PAYPAL");
        System.out.println("Amount: "+amount);
    }
}
