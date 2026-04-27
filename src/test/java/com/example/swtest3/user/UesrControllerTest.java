package com.example.swtest3.user;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(UesrController.class)
class UesrControllerTest {
    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    UserService userService;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void ID로_유저를_조회함() throws Exception{
        // given
        User user = new User(1L, "이다영", "dyl@naver.com");
        when(userService.findById(1L)).thenReturn(user);

        // when & then
        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("이다영"))
                .andExpect(jsonPath("$.email").value("dyl@naver.com"));
    }

    @Test
    void 유저를_생성함() throws Exception{
        User input = new User("이다영", "dyl@naver.com");
        User saved = new User(1L, "이다영", "dyl@naver.com");
        when(userService.register(any(User.class))).thenReturn(saved);

        mockMvc.perform(
                post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input))

        )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("이다영"));
    }

    @Test
    void 존재하지_않는_유저_조회시_404반환함() throws Exception{
        when(userService.findById(999L))
                .thenThrow(new IllegalArgumentException("존재하지 않는 유저입니다."));

        mockMvc.perform(get("/users/999"))
                .andExpect(status().isNotFound());
    }
}