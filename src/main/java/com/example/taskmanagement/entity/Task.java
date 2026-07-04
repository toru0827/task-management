package com.example.taskmanagement.entity;

import jakarta.persistence.*;

// JPA Entity
// DBテーブルとマッピングされるクラス
@Entity

// テーブル名指定
@Table(name = "tasks")
public class Task extends BaseEntity {

    // ==============================
    // タスクID
    // 主キー
    // ==============================

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // DB側で自動採番
    private Long id;

    // ==============================
    // タスクタイトル
    // ==============================
    private String title;

    // ==============================
    // タスク内容
    // ==============================
    private String content;

    // ==============================
    // タスクステータス
    // TODO
    // IN_PROGRESS
    // DONE
    // ==============================

    @Enumerated(EnumType.STRING)
    // Enumを文字列としてDB保存
    //
    // 例:
    // TODO
    // DONE
    private TaskStatus status;

    // ==============================
    // 優先度
    // LOW
    // MEDIUM
    // HIGH
    // ==============================

    @Enumerated(EnumType.STRING)
    // Enumを文字列としてDB保存
    private Priority priority;

    // ==============================
    // 担当ユーザー
    // ==============================

    @ManyToOne
    // 多Task : 1User

    @JoinColumn(name = "user_id")
    // FKカラム名
    private User user;


    // ==============================
    // getter / setter
    // ==============================

    // タスクID取得
    public Long getId() {

        return id;
    }

    // タイトル取得
    public String getTitle() {

        return title;
    }

    // タイトル設定
    public void setTitle(String title) {

        this.title = title;
    }

    // 内容取得
    public String getContent() {

        return content;
    }

    // 内容設定
    public void setContent(String content) {

        this.content = content;
    }

    // ステータス取得
    public TaskStatus getStatus() {

        return status;
    }

    // ステータス設定
    public void setStatus(TaskStatus status) {

        this.status = status;
    }

    // 優先度取得
    public Priority getPriority() {

        return priority;
    }

    // 優先度設定
    public void setPriority(Priority priority) {

        this.priority = priority;
    }

    // 担当ユーザー取得
    public User getUser() {
        return user;
    }

    // 担当ユーザー設定
    public void setUser(User user) {
        this.user = user;
    }
}