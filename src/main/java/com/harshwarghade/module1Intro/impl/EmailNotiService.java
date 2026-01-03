package com.harshwarghade.module1Intro.impl;

import com.harshwarghade.module1Intro.NotificationService;
import org.springframework.stereotype.Component;

@Component
public class EmailNotiService implements NotificationService {
    @Override
    public void send(String msg) {
        System.out.println("Sending Email.."+msg);
    }
}
