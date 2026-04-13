package com.example.messagesendproducer.chat.websocket;

import com.example.messagesendproducer.chat.dto.SendMessageResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChatWebSocketHandler {

    private final SimpMessagingTemplate messagingTemplate;

    public void broadcast(SendMessageResponseDto response) {

        String destination = "/sub/chat/" + response.getRoomId();

        messagingTemplate.convertAndSend(destination, response);
    }
}
