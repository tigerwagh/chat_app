package com.example.consumer.entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "chat_messages")
public class ChatMessage {

    @Id
    private String id;
    private String sender;
    private String content;
    private String room;  // chat room name (Kafka topic)
    private long timestamp;

    public ChatMessage() {
    }

    public ChatMessage(String id, String sender, String content, String room, long timestamp) {
        this.id = id;
        this.sender = sender;
        this.content = content;
        this.room = room;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
