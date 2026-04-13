package com.example.messagesendproducer.chat.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SendMessageRequestDto {
    private Long roomId;
    private Long senderId;
    private String content;
}
