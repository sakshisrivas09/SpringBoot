package com.example.service;

import org.springframework.stereotype.Service;
import com.example.repository.UserRepository;

import java.util.List;
@Service
public class UserService {
    private UserRepository userRepository;

    public void addUser(String name) {

    }

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<String> getAllUsers() {
        return userRepository.findAll();
    }
}
