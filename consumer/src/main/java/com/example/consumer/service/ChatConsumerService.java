package com.example.consumer.service;

import com.example.consumer.entity.ChatMessage;
import com.example.consumer.repository.ChatMessageRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
public class ChatConsumerService {
    private final ChatMessageRepository chatMessageRepository;


    public ChatConsumerService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    @KafkaListener(topics = "chat-room-101", groupId = "chat-group")
    public void consume(String message) {
        System.out.println("Received message: " + message);

        // Save to MongoDB
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setContent(message);
        chatMessage.setTimestamp(System.currentTimeMillis());
        chatMessage.setRoom("chat-room-101");

        chatMessageRepository.save(chatMessage);
    }
}

