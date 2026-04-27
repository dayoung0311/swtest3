package com.example.swtest3.user;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    UserRepository userRepository;
    EmailClient emailClient;

    public UserService(UserRepository userRepository, EmailClient emailClient) {
        this.userRepository = userRepository;
        this.emailClient = emailClient;
    }

    User register(User user) {
        emailClient.sendWelcomeEmail(user.email);
        return userRepository.save(user);
    }

    User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재히지 않는 유저입니다."));
    }

    List<User> findAll() {
        return userRepository.findAll();
    }
}
