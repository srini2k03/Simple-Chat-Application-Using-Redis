package com.example.chatapplication.model;

import lombok.Data;

@Data
public class ChatMessage {
    private String participant;
    private String message;
    private String timestamp;
}
