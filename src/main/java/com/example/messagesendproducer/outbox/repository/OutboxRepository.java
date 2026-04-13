package com.example.messagesendproducer.outbox.repository;

import com.example.messagesendproducer.outbox.domain.OutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OutboxRepository extends JpaRepository<OutboxEvent, Long> {

    List<OutboxEvent> findTop100ByStatus(OutboxEvent.Status status);
}
