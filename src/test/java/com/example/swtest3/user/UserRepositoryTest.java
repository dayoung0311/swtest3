package com.example.swtest3.user;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {
    @Autowired
    UserRepository userRepository;

    @Autowired
    TestEntityManager entityManager;

    @Test
    void 유저를_저장하고_조회함() {
        User user = new User("이다영", "dyl@naver.com");

        User saved = userRepository.save(user);

        assertNotNull(saved.getId());
        Optional<User> found = userRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("이다영", found.get().getName());
    }

    @Test
    void 이메일로_유저를_조회함() {
        entityManager.persist(new User("이다영", "dyl@naver.com"));
        entityManager.persist(new User("김영희", "kim@naver.com"));
        entityManager.flush();

        Optional<User> result = userRepository.findByEmail("kim@naver.com");

        assertTrue(result.isPresent());
        assertEquals("김영희", result.get().getName());
    }
}