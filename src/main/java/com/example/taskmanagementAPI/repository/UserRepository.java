package com.example.taskmanagementAPI.repository;

import com.example.taskmanagementAPI.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // No extra methods needed for now
}
