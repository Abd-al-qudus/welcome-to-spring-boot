package com.phoenix.store;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * this was created to use dependency injection
 * i switched to inversion of control
 */

@Component
public class OrderServices {
    public PaymentServices paymentServices;

    @Autowired
    public OrderServices(PaymentServices paymentServices){
        this.paymentServices = paymentServices;
    }

    public void processOrder(){
        paymentServices.processPayment(20);
    }

    public void setPaymentServices(PaymentServices paymentServices){
        this.paymentServices = paymentServices;
    }
}
