package com.example.consumer.controller;



import com.example.consumer.entity.ChatMessage;
import com.example.consumer.repository.ChatMessageRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ChatController {

    private final ChatMessageRepository chatMessageRepository;

    public ChatController(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    // Get all chat messages
    @GetMapping("/chats")
    public List<ChatMessage> getAllChats() {
        return chatMessageRepository.findAll();
    }

    // Get chat messages by room name
    @GetMapping("/chats/{room}")
    public List<ChatMessage> getChatsByRoom(@PathVariable String room) {
        return chatMessageRepository.findAll().stream()
                .filter(chat -> chat.getRoom().equalsIgnoreCase(room))
                .toList();
    }
}


