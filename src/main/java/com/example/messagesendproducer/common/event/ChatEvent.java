package com.example.messagesendproducer.common.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ChatEvent {

    private String eventId;
    private Long messageId;
    private Long roomId;
    private Long senderId;
    private String content;
}
