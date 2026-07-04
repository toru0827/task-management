package com.example.taskmanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// 指摘Entity
@Entity

// テーブル名
@Table(name = "reviews")
public class Review extends BaseEntity {

    // ==============================
    // 指摘ID
    // ==============================
    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ==============================
    // 指摘内容
    // ==============================
    private String comment;

    // ==============================
    // レビュー担当者
    // ==============================
    private String reviewerName;

    // ==============================
    // 対象Task
    // 多Review : 1Task
    // ==============================
    @ManyToOne

    @JoinColumn(name = "task_id")
    private Task task;

    // ==============================
    // getter / setter
    // ==============================

    public Long getId() {
        return id;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getReviewerName() {
        return reviewerName;
    }

    public void setReviewerName(
            String reviewerName) {

        this.reviewerName = reviewerName;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }
}