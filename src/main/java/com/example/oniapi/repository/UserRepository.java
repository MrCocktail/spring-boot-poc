package com.example.oniapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.oniapi.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
