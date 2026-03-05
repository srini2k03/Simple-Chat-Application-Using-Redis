package com.example.chatapplication.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class RedisSubscriber implements MessageListener {

    private final ObjectMapper objectMapper;

    public RedisSubscriber(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void onMessage(Message message, byte[] pattern) {
        try {
            // Handle incoming messages
            String channel = new String(message.getChannel());
            String messageBody = new String(message.getBody());
            System.out.println("Received message from channel '" + channel + "': " + messageBody);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
