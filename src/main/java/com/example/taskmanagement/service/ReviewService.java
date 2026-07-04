package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.ReviewCreateRequest;
import com.example.taskmanagement.dto.ReviewResponse;
import com.example.taskmanagement.dto.ReviewUpdateRequest;
import com.example.taskmanagement.entity.Review;
import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.repository.ReviewRepository;
import com.example.taskmanagement.repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    // Review Repository
    private final ReviewRepository reviewRepository;

    // Task Repository
    private final TaskRepository taskRepository;

    // コンストラクタDI
    public ReviewService(
            ReviewRepository reviewRepository,
            TaskRepository taskRepository
    ) {

        this.reviewRepository = reviewRepository;
        this.taskRepository = taskRepository;
    }

    // ==============================
    // Review登録
    // ==============================
    public void create(
            ReviewCreateRequest request
    ) {

        // 対象Task取得
        // 論理削除済みは除外
        Task task = taskRepository
                .findByIdAndDeletedFalse(
                        request.getTaskId()
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "Task not found"
                        ));

        // Review Entity生成
        Review review = new Review();

        // リクエスト値設定
        review.setComment(
                request.getComment());

        review.setReviewerName(
                request.getReviewerName());

        // Task紐付け
        review.setTask(task);

        // DB保存
        reviewRepository.save(review);
    }

    // ==============================
    // Task単位Review一覧取得
    // ==============================
    public List<ReviewResponse> findByTaskId(
            Long taskId
    ) {

        // Review一覧取得
        List<Review> reviews =
                reviewRepository
                        .findByTaskIdAndDeletedFalse(
                                taskId);

        // Entity → DTO変換
        return reviews.stream()
                .map(this::toResponse)
                .toList();
    }

    // ==============================
    // Review詳細取得
    // ==============================
    public ReviewResponse findById(Long id) {

        // Review取得
        Review review = reviewRepository.findById(id).orElseThrow(() -> new RuntimeException("Review not found"));

        // DTO変換
        return toResponse(review);
    }
    // ==============================
    // Review更新
    // ==============================
    public void update(
            Long id,
            ReviewUpdateRequest request
    ) {

        // Review取得
        Review review =
                reviewRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Review not found"
                                ));

        // 値更新
        review.setComment(
                request.getComment());

        review.setReviewerName(
                request.getReviewerName());

        // DB保存
        reviewRepository.save(review);
    }

    // ==============================
    // Review削除
    // ==============================
    public void delete(
            Long id
    ) {

        // Review取得
        Review review =
                reviewRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Review not found"
                                ));

        // 論理削除
        review.setDeleted(true);

        // DB保存
        reviewRepository.save(review);
    }

    // ==============================
    // Entity → DTO変換
    // ==============================
    private ReviewResponse toResponse(
            Review review
    ) {

        // Response DTO生成
        ReviewResponse response =
                new ReviewResponse();

        response.setId(review.getId());

        response.setComment(
                review.getComment());

        response.setReviewerName(
                review.getReviewerName());

        // Task ID設定
        response.setTaskId(
                review.getTask().getId());

        return response;
    }
}