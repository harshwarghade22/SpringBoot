package com.harshwarghade.module1Intro.impl;

import com.harshwarghade.module1Intro.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
@Qualifier("emailNoti")
public class EmailNotiService implements NotificationService {
    @Override
    public void send(String msg) {
        System.out.println("Sending Email.."+msg);
    }
}
