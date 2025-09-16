package com.example;

public class UPIProcessor implements PaymentProcessor {
    @Override
    public void process(){
        System.out.println("Processing the payment via UPI...");
    }
}
