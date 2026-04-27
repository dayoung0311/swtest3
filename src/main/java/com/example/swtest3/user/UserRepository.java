package com.example.swtest3.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
//    User save(User user);
//    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);
    List<User> findByNameContaining(String keyword);
}
