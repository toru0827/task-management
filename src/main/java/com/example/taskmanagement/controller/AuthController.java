package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.LoginRequest;
import com.example.taskmanagement.dto.LoginResponse;
import com.example.taskmanagement.dto.RefreshRequest;
import com.example.taskmanagement.dto.auth.RegisterRequest;
import com.example.taskmanagement.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * ユーザー登録
     */
    @PostMapping("/register")
    public ResponseEntity<Void> register(

            @RequestBody
            RegisterRequest request
    ) {

        authService.register(request);

        return ResponseEntity.ok().build();
    }

    /**
     * ログイン
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(

            @RequestBody
            LoginRequest request
    ) {

        return ResponseEntity.ok(
                authService.login(request)
        );
    }

    /**
     * Refresh API
     */
    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(

            @RequestBody
            RefreshRequest request
    ) {

        return ResponseEntity.ok(
                authService.refresh(request)
        );
    }
}