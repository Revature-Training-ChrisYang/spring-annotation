package com.revature.spring.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class PaymentProcessor {
    // @Autowired
    // @Qualifier("creditCard")
    private IPayment payment;

    public PaymentProcessor() {}

    @Autowired
    public PaymentProcessor(@Qualifier("payPal") IPayment payment) {
        this.payment = payment;
    }
    
    // @Autowired
    // @Qualifier("mySecondCreditCard")
    public void setPayment(IPayment payment) {
        this.payment = payment;
    }

    public void processPayment() {
        payment.pay();
    }
}
