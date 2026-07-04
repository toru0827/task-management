package com.example.taskmanagement.dto;

// Review Response DTO
public class ReviewResponse {

    private Long id;

    private String comment;

    private String reviewerName;

    private Long taskId;

    // getter / setter

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }
}