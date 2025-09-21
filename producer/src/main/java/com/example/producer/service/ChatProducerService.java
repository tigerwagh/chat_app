package com.example.producer.service;


import com.example.producer.entity.ChatMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ChatProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public void sendMessage(ChatMessage chatMessage) {
        try {
            String topic = "chat-room-" + chatMessage.getRoomId();
            String messageJson = objectMapper.writeValueAsString(chatMessage);
            kafkaTemplate.send(topic, messageJson);
            System.out.println("Produced message -> " + messageJson);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
