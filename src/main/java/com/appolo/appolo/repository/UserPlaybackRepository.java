package com.appolo.appolo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.appolo.appolo.entity.UserPlayback;

public interface UserPlaybackRepository extends JpaRepository<UserPlayback, Long> {
    Optional<UserPlayback> findByUser_Email(String email);
}
