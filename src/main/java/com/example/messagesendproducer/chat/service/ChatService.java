package com.example.messagesendproducer.chat.service;

import com.example.messagesendproducer.chat.domain.ChatSendMessage;
import com.example.messagesendproducer.chat.dto.SendMessageRequestDto;
import com.example.messagesendproducer.chat.dto.SendMessageResponseDto;
import com.example.messagesendproducer.chat.repository.MessageRepository;
import com.example.messagesendproducer.chat.websocket.ChatWebSocketHandler;
import com.example.messagesendproducer.common.event.ChatEvent;
import com.example.messagesendproducer.outbox.domain.OutboxEvent;
import com.example.messagesendproducer.outbox.repository.OutboxRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final MessageRepository messageRepository;
    private final OutboxRepository outboxRepository;
    private final ChatWebSocketHandler webSocketHandler;

    @Transactional
    public void sendMessage(SendMessageRequestDto request) {

        // 1. 메시지 저장
        ChatSendMessage message = messageRepository.save(
                new ChatSendMessage(
                        request.getRoomId(),
                        request.getSenderId(),
                        request.getContent(),
                        LocalDateTime.now()
                )
        );

        // 2. 이벤트 생성
        ChatEvent event = new ChatEvent(
                UUID.randomUUID().toString(),
                message.getId(),
                message.getRoomId(),
                message.getSenderId(),
                message.getContent()
        );

        // 3. Outbox 저장
        OutboxEvent outbox = new OutboxEvent(
                event.getEventId(),
                "CHAT_MESSAGE",
                String.valueOf(message.getRoomId()),
                toJson(event),
                OutboxEvent.Status.PENDING,
                LocalDateTime.now()
        );
        outboxRepository.save(outbox);

        // 4. WebSocket 즉시 전송
        SendMessageResponseDto response = new SendMessageResponseDto(
                message.getId(),
                message.getRoomId(),
                message.getSenderId(),
                message.getContent(),
                message.getCreatedAt()
        );

        webSocketHandler.broadcast(response);
    }

    private String toJson(Object object) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Json 직렬화 실패", e);
        }
    }
}
