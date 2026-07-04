package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.UserCreateRequest;
import com.example.taskmanagement.dto.UserResponse;
import com.example.taskmanagement.dto.UserUpdateRequest;
import com.example.taskmanagement.service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // コンストラクタDI
    public UserController(
            UserService userService) {

        this.userService = userService;
    }

    // ==============================
    // ユーザー登録API
    // ==============================
    @PostMapping
    public void create(

            @Valid
            @RequestBody
            UserCreateRequest request
    ) {

        userService.create(request);
    }

    // ==============================
    // ユーザー一覧取得API
    // ==============================
    @GetMapping
    public List<UserResponse> findAll() {

        return userService.findAll();
    }

    // ==============================
    // ユーザー詳細取得API
    // ==============================
    @GetMapping("/{id}")
    public UserResponse findById(

            @PathVariable
            Long id
    ) {

        return userService.findById(id);
    }

    // ==============================
    // ユーザー更新API
    // ==============================
    @PutMapping("/{id}")
    public void update(

            @PathVariable
            Long id,

            @RequestBody
            UserUpdateRequest request
    ) {

        userService.update(id, request);
    }

    // ==============================
    // ユーザー削除API
    // ==============================
    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable
            Long id
    ) {

        userService.delete(id);
    }
}