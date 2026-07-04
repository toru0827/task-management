package com.example.taskmanagement.repository;

import com.example.taskmanagement.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// User Repository
public interface UserRepository
        extends JpaRepository<User, Long> {

    // 論理削除されていないユーザー取得
    Optional<User> findByIdAndDeletedFalse(
            Long id);

    Optional<User> findByEmailAndDeletedFalse(
            String email);

    Optional<User> findByEmail(
            String email);

}