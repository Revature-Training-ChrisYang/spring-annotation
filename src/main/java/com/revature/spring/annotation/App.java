package com.revature.spring.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfiguration.class);

        // Used @Bean configuration with CreditCard
        PaymentProcessor paymentProcessor = context.getBean("myPaymentProcessor", PaymentProcessor.class);
        paymentProcessor.processPayment();

        // Constructor injection with PayPal
        PaymentProcessor payPalPayment = context.getBean("paymentProcessor", PaymentProcessor.class);
        payPalPayment.processPayment();

        ((AnnotationConfigApplicationContext)context).close();
    }
}
