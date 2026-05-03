package com.kafkaproducer.controller;

import com.kafkaproducer.service.KafkaMessagePublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/producer-app")
public class EventController {

	@Autowired
	private KafkaMessagePublisher publisher;

	@PostMapping("/publish")
	public ResponseEntity<?> publishMessage(@RequestParam String message) {
		System.out.println("Welcome: " + message);
		try{
			for(int i = 0; i < 10000; i++) {
				publisher.sendMessageToTopic(message + " : " + i);
			}
			return ResponseEntity.ok("Message published successfully");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
}
