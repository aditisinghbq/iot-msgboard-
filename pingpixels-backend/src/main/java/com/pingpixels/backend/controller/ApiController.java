package com.pingpixels.backend.controller;

import com.pingpixels.backend.model.Message;
import com.pingpixels.backend.service.MessageService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private MessageService messageService;

    // Endpoint: POST /api/send
    @PostMapping("/send")
    public Message sendMessage(@RequestBody MessageRequest request) {
        // Delegate to the Service (The Brain)
        return messageService.sendMessage(
                request.getSenderId(),
                request.getRecipientId(),
                request.getContent()
        );
    }

    // A simple DTO (Data Transfer Object) to hold incoming JSON
    @Data
    static class MessageRequest {
        private UUID senderId;
        private UUID recipientId;
        private String content;
    }
}