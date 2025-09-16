package com.example;

public class CreditCardProcessor implements PaymentProcessor {
    @Override
    public void process(){
        System.out.println("Processing the payment via CreditCard");
    }
}
