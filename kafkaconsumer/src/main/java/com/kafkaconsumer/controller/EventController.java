package com.kafkaconsumer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

	@GetMapping("/health")
	public String health() {
		return "Kafka Consumer is running!";
	}
}
