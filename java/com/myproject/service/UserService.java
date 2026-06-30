package com.myproject.service;

import com.myproject.model.User;
import com.myproject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    private OAuth2AuthenticationToken currentAuth;

    public User findByEmail(String email){
        return this.userRepository.findByEmail(email);
    }

    public User save(User user){
        return this.userRepository.save(user);
    }

    public void setCurrentAuthentication(OAuth2AuthenticationToken authentication) {
        this.currentAuth = authentication;
    }

    public OAuth2AuthenticationToken getCurrentAuthentication() {
        return this.currentAuth;
    }
}
