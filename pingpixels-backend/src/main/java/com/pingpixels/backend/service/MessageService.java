package com.pingpixels.backend.service;

import com.pingpixels.backend.model.*;
import com.pingpixels.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class MessageService {

    @Autowired
    private FriendshipRepository friendshipRepository;

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate; // The WebSocket Pusher

    public Message sendMessage(UUID senderId, UUID recipientId, String content) {

        // 1. LOGIC: Are they friends?
        boolean areFriends = friendshipRepository.areFriends(senderId, recipientId);

        // In a real app, we would throw an error here.
        // For testing right now, we will just print a warning if they aren't friends.
        if (!areFriends) {
            System.out.println("WARNING: These users are not friends in the DB yet!");
        }

        // 2. Retrieve Objects from DB
        User sender = userRepository.findById(senderId).orElseThrow(() -> new RuntimeException("Sender not found"));
        User recipient = userRepository.findById(recipientId).orElseThrow(() -> new RuntimeException("Recipient not found"));

        // 3. Save Message to DB
        Message msg = new Message();
        msg.setSender(sender);
        msg.setRecipient(recipient);
        msg.setContent(content);

        Message savedMsg = messageRepository.save(msg);

        // 4. REAL-TIME: Push to the hardware (IoT) topic
        // "topic/device/{userId}" is where the ESP8266 is listening
        messagingTemplate.convertAndSend("/topic/device/" + recipientId, savedMsg);

        System.out.println("Message sent from " + sender.getUsername() + " to " + recipient.getUsername());
        return savedMsg;
    }
}