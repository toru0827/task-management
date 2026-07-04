package com.example.taskmanagement.dto;

import jakarta.validation.constraints.NotBlank;

// ログインRequest
public class LoginRequest {

    @NotBlank
    private String email;

    @NotBlank
    private String password;

    // getter/setter

    public String getEmail() {
        return email;
    }

    public void setEmail(
            String email) {

        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(
            String password) {

        this.password = password;
    }
}