package com.example.consumer.controller;

import com.example.consumer.entity.MessageEntity;
import com.example.consumer.repository.MessageRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private final MessageRepository repository;
    public MessageController(MessageRepository repository) { this.repository = repository; }

    @GetMapping
    public List<MessageEntity> all() { return repository.findAll(); }
}
