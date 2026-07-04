package com.example.taskmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import com.example.taskmanagement.entity.Role;

// ユーザー登録Request DTO
public class UserCreateRequest {

    // ユーザー名
    @NotBlank
    private String name;

    // メールアドレス
    @NotBlank

    @Email
    private String email;

    @NotBlank
    private String password;

    private Role role;


    // getter / setter

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public String getEmail() {

        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(
            String password) {

        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

}