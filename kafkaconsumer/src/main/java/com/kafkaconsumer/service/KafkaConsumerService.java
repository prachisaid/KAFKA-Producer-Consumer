package com.kafkaconsumer.service;

import com.kafkaconsumer.Entity.MessageEntity;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KafkaConsumerService {

	@Autowired
	private MessageService messageService;

//	@KafkaListener(topics = "test-topic", groupId = "my-consumer-group", concurrency = "3")
//	public void consume(ConsumerRecord<String,String> record) {
//
//		System.out.println(
//			"Thread=" + Thread.currentThread().getName() +
//				", Message=" + record.value() +
//				", Partition=" + record.partition() +
//				", Offset=" + record.offset()
//		);
//
//		messageService.saveMessage(record.value());
//	}

	@KafkaListener(topics = "test-topic", groupId = "my-consumer-group", concurrency = "3")
	public void consume(List<String> record) {

		System.out.println("Received batch size: " + record.size());

		messageService.saveBatch(record);
	}
}
