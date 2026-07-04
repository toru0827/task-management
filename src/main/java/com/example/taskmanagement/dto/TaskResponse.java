package com.example.taskmanagement.dto;

import com.example.taskmanagement.entity.Priority;
import com.example.taskmanagement.entity.TaskStatus;

import java.util.List;

public class TaskResponse {

    private Long id;

    private String title;

    private String content;

    private TaskStatus status;

    private Priority priority;

    private String userName;

    // Review一覧
    private List<ReviewResponse> reviews;


    public Long getId() {

        return id;
    }

    public void setId(Long id) {

        this.id = id;
    }

    public String getTitle() {

        return title;
    }

    public void setTitle(String title) {

        this.title = title;
    }

    public String getContent() {

        return content;
    }

    public void setContent(String content) {

        this.content = content;
    }

    public TaskStatus getStatus() {

        return status;
    }

    public void setStatus(TaskStatus status) {

        this.status = status;
    }

    public Priority getPriority() {

        return priority;
    }

    public void setPriority(Priority priority) {

        this.priority = priority;
    }
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<ReviewResponse> getReviews() {
        return reviews;
    }

    public void setReviews(
            List<ReviewResponse> reviews) {

        this.reviews = reviews;
    }

}