package com.example.consumer.repository;



import com.example.consumer.entity.ChatMessage;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ChatMessageRepository extends MongoRepository<ChatMessage, String> {
    // Custom queries can be added here if needed
}
