package com.revature.spring.annotation;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@Configuration
@ComponentScan(basePackages = "com.revature.spring.annotation")
public class AppConfiguration {
    @Bean
    public CreditCard myCreditCard() {
        return new CreditCard();
    }

    @Bean
    public PaymentProcessor myPaymentProcessor() {
        return new PaymentProcessor(myCreditCard());
    }
}
