package com.example.twitterApp.repository;

import com.example.twitterApp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByUsername(String username);

    User save(User userDto);
}
