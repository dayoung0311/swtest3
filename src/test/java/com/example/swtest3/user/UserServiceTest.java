package com.example.swtest3.user;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    UserRepository userRepository;

    @Mock
    EmailClient emailClient;

    @InjectMocks
    UserService userService;

    @Test
    void 유저_등록시_저장된_유저를_반환함(){
        // given
        User input = new User("이다영", "dyl@naver.com");
        when(userRepository.save(any(User.class))).thenReturn(input);

        // when
        User result = userService.register(input);

        // then
        assertEquals("이다영", result.name);
        assertEquals("dyl@naver.com", result.email);
    }

    @Test
    void 유저_등록시_환영_이메일이_발송됨() {
        // given
        User input = new User("이다영", "dyl@naver.com");

        // when
        userService.register(input);

        // then
        verify(emailClient).sendWelcomeEmail("dyl@naver.com");

    }

    @Test
    void 존재히지_않는_유저_조회시_예외_발생시킴() {
        // given
        when(userRepository.findById(999L))
                .thenThrow(new IllegalArgumentException("존재하지 않는 유저입니다."));


        // when & then
        assertThrows(
                IllegalArgumentException.class,
        () -> userService.findById((999L))
        );
    }

    @Test
    void 이메일_발송_실패시_예외를_발생시킴() {
        doThrow(new RuntimeException("이메일 서버 오류"))
                .when(emailClient).sendWelcomeEmail(anyString());

        User user = new User("이다영", "dyl@naver.com");

        assertThrows(RuntimeException.class, () -> userService.register(user));
    }
}