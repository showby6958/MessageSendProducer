package com.example.messagesendproducer.chat.controller;

import com.example.messagesendproducer.chat.dto.SendMessageRequestDto;
import com.example.messagesendproducer.chat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @MessageMapping("/chat.send")
    public void sendMessage(SendMessageRequestDto request) {

        chatService.sendMessage(request);
    }



}
