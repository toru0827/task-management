package com.example.taskmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// Review登録Request
public class ReviewCreateRequest {

    // 対象TaskID
    @NotNull
    private Long taskId;

    // 指摘内容
    @NotBlank
    private String comment;

    // レビュワー名
    @NotBlank
    private String reviewerName;

    // getter / setter

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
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
}