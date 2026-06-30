package com.myproject.service;

import com.myproject.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private final UserService userService;


    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {

        User user = userService.findByEmail(usernameOrEmail);

        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + usernameOrEmail);
        }


        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .build();
    }
}
