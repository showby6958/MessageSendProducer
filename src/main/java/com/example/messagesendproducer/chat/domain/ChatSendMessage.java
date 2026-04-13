package com.example.messagesendproducer.chat.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChatSendMessage {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long roomId;
    private Long senderId;
    private String content;

    private LocalDateTime createdAt;


    public ChatSendMessage(Long roomId, Long senderId, String content, LocalDateTime createdAt) {
        this.roomId = roomId;
        this.senderId = senderId;
        this.content = content;
        this.createdAt = createdAt;
    }
}
