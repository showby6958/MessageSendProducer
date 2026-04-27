package com.example.messagesendproducer.auth.service;

import com.example.messagesendproducer.auth.domain.User;
import com.example.messagesendproducer.auth.dto.OAuthAttributes;
import com.example.messagesendproducer.auth.repository.UserRepository;
import com.example.messagesendproducer.auth.security.oauth.CustomOAuth2User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest request) throws OAuth2AuthenticationException {

        OAuth2User oAuth2User = super.loadUser(request);

        String provider = request.getClientRegistration().getRegistrationId();

        OAuthAttributes attributes = OAuthAttributes.of(
                provider,
                oAuth2User.getAttributes()
        );

        User user = userRepository.findByEmail(attributes.getEmail())
                .map(existing -> {
                    existing.updateNickname(attributes.getNickname());
                    return existing;
                })
                .orElseGet(() -> userRepository.save(attributes.toEntity()));

        return new CustomOAuth2User(user, oAuth2User.getAttributes());
    }
}
