package com.revature.spring.annotation;

import org.springframework.stereotype.Component;

@Component
public class PayPal implements IPayment {
    public void pay() {
        System.out.println(59.99 + " paid using PayPal");
    }
}
