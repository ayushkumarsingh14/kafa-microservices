package com.example.producer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.beans.factory.annotation.Value;
import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic;

    public MessageController(KafkaTemplate<String, String> kafkaTemplate,
                             @Value("${app.topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    @PostMapping
    public ResponseEntity<String> publish(@RequestBody String payload) {
        String key = UUID.randomUUID().toString();
        kafkaTemplate.send(topic, key, payload);
        return ResponseEntity.accepted().body("sent:key=" + key);
    }
}
