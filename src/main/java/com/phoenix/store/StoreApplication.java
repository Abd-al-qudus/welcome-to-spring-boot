package com.phoenix.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.Order;

/**
 * this stripe payment and paypal payment in orderservices
 * demonstrates constructor dependency injection very important
 * the next line denotes setter dependency injection
 * and it is useful for optional dependencies
 * because forgetting to initialize the setter gives a NullPointerException
 *
 * useful tags
 * Component
 * Services
 * Controller
 * Repository
 *
 * MVC model
 *
 */

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
        OrderServices order = context.getBean(OrderServices.class);
        order.processOrder();
//        OrderServices orderServices = new OrderServices(new StripePaymentService());
//        orderServices.processOrder();

//        OrderServices newOrder = new OrderServices();
//        newOrder.setPaymentServices(new PayPalPaymentService());
//        newOrder.processOrder();
    }
}
