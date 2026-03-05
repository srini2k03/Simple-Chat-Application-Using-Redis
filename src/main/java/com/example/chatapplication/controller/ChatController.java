package com.example.chatapplication.controller;

import com.example.chatapplication.model.ChatMessage;
import com.example.chatapplication.model.ChatRoom;
import com.example.chatapplication.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chatapp")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chatrooms")
    public ResponseEntity<Object> createChatRoom(@RequestBody ChatRoom chatRoom) {
        return chatService.createChatRoom(chatRoom.getRoomName());
    }

    @PostMapping("/chatrooms/{roomId}/join")
    public ResponseEntity<Object> joinChatRoom(@PathVariable String roomId, @RequestBody ChatMessage chatMessage) {
        return chatService.joinChatRoom(roomId, chatMessage.getParticipant());
    }

    @PostMapping("/chatrooms/{roomId}/messages")
    public ResponseEntity<Object> sendMessage(@PathVariable String roomId, @RequestBody ChatMessage chatMessage) {
        return chatService.sendMessage(roomId, chatMessage);
    }

    @GetMapping("/chatrooms/{roomId}/messages")
    public ResponseEntity<Object> getChatHistory(@PathVariable String roomId, @RequestParam(defaultValue = "10") int limit) {
        return chatService.getChatHistory(roomId, limit);
    }
}
