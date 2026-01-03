package com.harshwarghade.module1Intro;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void pay(){
        System.out.println("Paying..");
    }

//    @PostConstruct
    public void afterInit(){
        System.out.println("Before  paying");
    }

//    @PreDestroy
    public void beforeDestroy(){
        System.out.println("Payment is done");
    }
}
