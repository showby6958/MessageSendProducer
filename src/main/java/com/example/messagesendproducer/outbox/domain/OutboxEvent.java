package com.example.messagesendproducer.outbox.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OutboxEvent {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String eventId;
    private String eventType; // topic

    private String aggregateId; // partition Key (e.g roomId)

    @Lob
    private String payload;

    @Enumerated(EnumType.STRING)
    private Status status;

    public LocalDateTime createdAt;

    public enum Status {
        PENDING, SENT
    }

    public void markSent() {
        this.status = Status.SENT;
    }

    public OutboxEvent(String eventId, String eventType, String aggregateId, String payload, Status status, LocalDateTime createdAt) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.aggregateId = aggregateId;
        this.payload = payload;
        this.status = status;
        this.createdAt = createdAt;
    }
}
