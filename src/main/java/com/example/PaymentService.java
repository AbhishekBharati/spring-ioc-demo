package com.example;

public class PaymentService {
    private PaymentProcessor paymentProcessor;

    public void setProcessor(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void makePayment(){
        System.out.println("Initializing Payment...");
        paymentProcessor.process();
    }
}
