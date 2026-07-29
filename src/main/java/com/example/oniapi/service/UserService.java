package com.example.oniapi.service;

import com.example.oniapi.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<com.example.oniapi.entity.User> getAllUsers() {
        return userRepository.findAll();
    }

    public com.example.oniapi.entity.User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public com.example.oniapi.entity.User createUser(com.example.oniapi.entity.User user) {
        return userRepository.save(user);
    }

    public com.example.oniapi.entity.User updateUser(Long id, com.example.oniapi.entity.User userDetails) {
        com.example.oniapi.entity.User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            user.setUsername(userDetails.getUsername());
            user.setPassword(userDetails.getPassword());
            return userRepository.save(user);
        }
        return null;
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}
