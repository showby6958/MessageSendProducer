package com.example.messagesendproducer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MessageSendProducerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MessageSendProducerApplication.class, args);
	}

}
