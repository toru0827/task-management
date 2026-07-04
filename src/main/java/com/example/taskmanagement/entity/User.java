package com.example.taskmanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

// ユーザーEntity
@Entity

// テーブル名
@Table(name = "users")
public class User extends BaseEntity {

    // ==============================
    // ユーザーID
    // ==============================
    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ==============================
    // ユーザー名
    // ==============================
    private String name;

    // ==============================
    // メールアドレス
    // ==============================
    private String email;

    // パスワード
    private String password;

    // 権限
    @Enumerated(EnumType.STRING)
    private Role role;

    // ==============================
    // getter / setter
    // ==============================

    public Long getId() {

        return id;
    }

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