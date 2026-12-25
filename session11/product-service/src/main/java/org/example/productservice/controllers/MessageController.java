package org.example.productservice.controllers;

import lombok.RequiredArgsConstructor;
import org.example.productservice.models.services.impl.MessageService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestParam(name = "message",defaultValue = "") String message) {
        messageService.sendMessage(message);
        return ResponseEntity.status(201).body("Send Message successfully");
    }

}
