package com.kafkaconsumer.repository;

import com.kafkaconsumer.Entity.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<MessageEntity, Long> {
}
