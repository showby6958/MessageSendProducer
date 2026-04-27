package com.example.messagesendproducer.auth.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class User {

    @Id @GeneratedValue
    private Long id;

    private String email;
    private String nickname;

    private String provider;
    private String providerId;

    public void updateNickname(String nickname) {
        this.nickname = nickname;
    }
}
