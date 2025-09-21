package com.example.producer.controller;



import com.example.producer.entity.ChatMessage;
import com.example.producer.service.ChatProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ChatProducerService chatProducerService;

    @PostMapping("/send")
    public String sendMessage(@RequestBody ChatMessage chatMessage) {
        chatProducerService.sendMessage(chatMessage);
        return "Message sent to room " + chatMessage.getRoomId();
    }
}
