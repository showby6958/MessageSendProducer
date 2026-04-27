package com.example.messagesendproducer.auth.dto;

import lombok.Getter;

import java.util.Map;

@Getter
public class OAuthAttributes {

    private String email;
    private String nickname;
    private String provider;
    private String providerId;

    public static OAuthAttributes of(String provider, Map<String, Object> attributes) {

        if ("google".equals(provider)) {
            return ofGoogle(attributes);
//        } else if("Naver".equals(provider)) {
//            return ofNaver(attributes);
//        } else if("Kakao".equals(provider)) {
//            return ofKakao(attributes);
        } else {
            return null;
        }

    }

    private static OAuthAttributes ofGoogle(Map<String, Object> attributes) {
        OAuthAttributes attr = new OAuthAttributes();
        attr.email = (String) attributes.get("email");
        attr.nickname = (String) attributes.get("name");
        attr.provider = "google";
        attr.providerId = (String) attributes.get("sub");
        return attr;
    }
}
