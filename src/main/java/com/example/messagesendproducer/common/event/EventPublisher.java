package com.example.messagesendproducer.common.event;

public interface EventPublisher {

    void publish(String key, String payload);
}
