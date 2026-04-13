package com.example.messagesendproducer.chat.repository;

import com.example.messagesendproducer.chat.domain.ChatSendMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<ChatSendMessage, Long> {
}
