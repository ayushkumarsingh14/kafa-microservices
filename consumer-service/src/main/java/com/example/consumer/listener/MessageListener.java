package com.example.consumer.listener;

import com.example.consumer.entity.MessageEntity;
import com.example.consumer.repository.MessageRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class MessageListener {
    private final MessageRepository repository;
    private static final Logger logger = LoggerFactory.getLogger(MessageListener.class);

    public MessageListener(MessageRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "${app.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(String message) {
        logger.info("Consumed message: {}", message);
        MessageEntity e = new MessageEntity(message);
        repository.save(e);
    }
}
