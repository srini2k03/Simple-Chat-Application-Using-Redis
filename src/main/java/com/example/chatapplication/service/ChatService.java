package com.example.chatapplication.service;

import com.example.chatapplication.model.ChatMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    public ChatService(RedisTemplate<String, Object> redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public ResponseEntity<Object> createChatRoom(String roomName) {
        if (redisTemplate.hasKey("chatroom:" + roomName)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Chat room '" + roomName + "' already exists."));
        }
        redisTemplate.opsForHash().put("chatroom:" + roomName, "name", roomName);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Chat room '" + roomName + "' created successfully.");
        response.put("roomId", roomName);
        response.put("status", "success");
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<Object> joinChatRoom(String roomId, String participant) {
        if (!redisTemplate.hasKey("chatroom:" + roomId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Chat room '" + roomId + "' not found."));
        }
        redisTemplate.opsForSet().add("chatroom:" + roomId + ":participants", participant);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User '" + participant + "' joined chat room '" + roomId + "'.");
        response.put("status", "success");
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<Object> sendMessage(String roomId, ChatMessage chatMessage) {
        if (!redisTemplate.hasKey("chatroom:" + roomId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Chat room '" + roomId + "' not found."));
        }
        chatMessage.setTimestamp(Instant.now().toString());
        try {
            String messageJson = objectMapper.writeValueAsString(chatMessage);
            redisTemplate.opsForList().rightPush("chatroom:" + roomId + ":messages", messageJson);
            redisTemplate.convertAndSend(roomId, messageJson);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "Error sending message."));
        }
        Map<String, String> response = new HashMap<>();
        response.put("message", "Message sent successfully.");
        response.put("status", "success");
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<Object> getChatHistory(String roomId, int limit) {
        if (!redisTemplate.hasKey("chatroom:" + roomId)) {
            throw new ChatRoomNotFoundException("Chat room '" + roomId + "' not found.");
        }
        List<Object> messageJsonList = redisTemplate.opsForList().range("chatroom:" + roomId + ":messages", -limit, -1);
        if (messageJsonList == null) {
            return ResponseEntity.ok(Map.of("messages", List.of()));
        }
        List<ChatMessage> messages = messageJsonList.stream()
                .map(messageJson -> {
                    try {
                        return objectMapper.readValue((String) messageJson, ChatMessage.class);
                    } catch (Exception e) {
                        return null;
                    }
                })
                .collect(Collectors.toList());
        return ResponseEntity.ok(Map.of("messages", messages));
    }
}
