package com.example.swtest3.user;

import org.springframework.stereotype.Component;

@Component
public class EmailClientImpl implements EmailClient{
    @Override
    public void sendWelcomeEmail(String email) {
        System.out.println("이메일 발송: " + email);
    }
}
