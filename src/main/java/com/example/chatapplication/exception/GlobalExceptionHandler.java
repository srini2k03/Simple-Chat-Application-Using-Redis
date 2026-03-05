package com.example.chatapplication.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ChatRoomNotFoundException.class)
    public ResponseEntity<Object> handleChatRoomNotFoundException(ChatRoomNotFoundException ex) {
        return ResponseEntity.status(404).body(Map.of("message", ex.getMessage()));
    }

    @ExceptionHandler(DuplicateChatRoomException.class)
    public ResponseEntity<Object> handleDuplicateChatRoomException(DuplicateChatRoomException ex) {
        return ResponseEntity.status(409).body(Map.of("message", ex.getMessage()));
    }
}
