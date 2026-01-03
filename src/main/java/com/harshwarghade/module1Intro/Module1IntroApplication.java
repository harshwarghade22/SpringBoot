package com.harshwarghade.module1Intro;

import com.harshwarghade.module1Intro.impl.EmailNotiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroApplication implements CommandLineRunner {

//	@Autowired
	NotificationService notificationServiceObj; //dependancy injection

	public Module1IntroApplication(@Qualifier("emailNoti") NotificationService notificationServiceObj) {
		this.notificationServiceObj = notificationServiceObj;    // Constructor DI which is preffered
	}

	public static void main(String[] args) {
		SpringApplication.run(Module1IntroApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		NotificationService notificationServiceObj=new EmailNotiService();

		notificationServiceObj.send("Harsh here");
	}
}
