package com.example.twitterApp.service;

import com.example.twitterApp.model.User;
import com.example.twitterApp.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    User findByUsername(String username);

    User save(User userDto);


}
