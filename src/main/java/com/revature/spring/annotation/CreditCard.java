package com.revature.spring.annotation;

import org.springframework.stereotype.Component;

@Component
public class CreditCard implements IPayment {
    public void pay() {
        System.out.println(42.99 + " paid using Credit Card");
    }
}
