package com.kafkaconsumer.service;

import com.kafkaconsumer.Entity.MessageEntity;
import com.kafkaconsumer.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageService {

	private final MessageRepository repository;

	public MessageService(MessageRepository repository) {
		this.repository = repository;
	}

	public void saveBatch(List<String> message) {
		List<MessageEntity> entity = message.stream()
			.map(msg -> {
				MessageEntity e = new MessageEntity();
				e.setMessage(msg);
				return e;
			}).collect(Collectors.toList());

		repository.saveAll(entity);
		System.out.println("Saved batch of size: " + entity.size());
	}
}
