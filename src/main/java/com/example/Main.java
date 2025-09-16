package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Load ApplicationContext from XML.
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

//        Get a Bean from Container :-
        HelloService hello = (HelloService) context.getBean("helloService");
        PaymentService paymentService = (PaymentService) context.getBean("paymentService");
//        use  bean :-
        hello.sayHello();
        paymentService.makePayment();
    }
}