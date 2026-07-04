package com.example.taskmanagement.repository;

import com.example.taskmanagement.entity.Review;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Review Repository
public interface ReviewRepository
        extends JpaRepository<Review, Long> {

    // Task単位Review取得
    List<Review> findByTaskIdAndDeletedFalse(
            Long taskId);
}