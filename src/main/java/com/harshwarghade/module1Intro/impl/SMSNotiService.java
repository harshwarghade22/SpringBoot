package com.harshwarghade.module1Intro.impl;

import com.harshwarghade.module1Intro.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("smsNoti")
public class SMSNotiService implements NotificationService {
    @Override
    public void send(String msg) {
        System.out.println("Sending SMS"+msg);
    }
}
