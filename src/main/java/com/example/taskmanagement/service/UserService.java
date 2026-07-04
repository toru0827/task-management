package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.UserCreateRequest;
import com.example.taskmanagement.dto.UserResponse;
import com.example.taskmanagement.dto.UserUpdateRequest;
import com.example.taskmanagement.entity.Role;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    // コンストラクタDI
    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ==============================
    // ユーザー登録
    // ==============================
    public void create(
            UserCreateRequest request
    ) {

        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        // role設定
        if (request.getRole() == null) {

            user.setRole(Role.USER);

        } else {

            user.setRole(request.getRole());
        }

        // BCrypt暗号化
        String encodedPassword =
                passwordEncoder.encode(
                        request.getPassword()
                );

        user.setPassword(encodedPassword);

        userRepository.save(user);
    }

    // ==============================
    // ユーザー一覧取得
    // ==============================
    public List<UserResponse> findAll() {

        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // ==============================
    // ユーザー詳細取得
    // ==============================
    public UserResponse findById(Long id) {

        User user = userRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));

        return toResponse(user);
    }

    // ==============================
    // ユーザー更新
    // ==============================
    public void update(
            Long id,
            UserUpdateRequest request) {

        User user = userRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        userRepository.save(user);
    }

    // ==============================
    // ユーザー削除（論理削除）
    // ==============================
    public void delete(Long id) {

        User user = userRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));

        user.setDeleted(true);

        userRepository.save(user);
    }

    // ==============================
    // Entity → DTO変換
    // ==============================
    private UserResponse toResponse(
            User user) {

        UserResponse response =
                new UserResponse();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());

        return response;
    }
}