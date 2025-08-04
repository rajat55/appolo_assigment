package com.appolo.appolo.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.appolo.appolo.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {
    
    Optional<User> findByEmail(String email);
}

