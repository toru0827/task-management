package com.example.taskmanagement.dto;

import jakarta.validation.constraints.NotBlank;

// Review更新Request
public class ReviewUpdateRequest {

    // 指摘内容
    @NotBlank
    private String comment;

    // レビュワー名
    @NotBlank
    private String reviewerName;

    // getter / setter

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