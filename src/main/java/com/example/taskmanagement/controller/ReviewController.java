package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.ReviewCreateRequest;
import com.example.taskmanagement.dto.ReviewResponse;
import com.example.taskmanagement.dto.ReviewUpdateRequest;
import com.example.taskmanagement.service.ReviewService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

// Review API共通URL
@RequestMapping("/api/reviews")
public class ReviewController {

    // Review Service
    private final ReviewService reviewService;

    // コンストラクタDI
    public ReviewController(
            ReviewService reviewService
    ) {

        this.reviewService = reviewService;
    }

    // ==============================
    // Review登録API
    // POST /api/reviews
    // ==============================
    @PostMapping
    public void create(

            // RequestBody受取
            @Valid

            @RequestBody
            ReviewCreateRequest request
    ) {

        // Serviceへ処理委譲
        reviewService.create(request);
    }

    // ==============================
    // Task単位Review一覧取得API
    // GET /api/reviews/task/{taskId}
    // ==============================
    @GetMapping("/task/{taskId}")
    public List<ReviewResponse> findByTaskId(

            // Task ID取得
            @PathVariable
            Long taskId
    ) {

        // Serviceへ処理委譲
        return reviewService.findByTaskId(
                taskId);
    }

    // ==============================
    // Review詳細取得API
    // GET /api/reviews/{id}
    // ==============================
    @GetMapping("/{id}")
    public ReviewResponse findById(

            // Review ID
            @PathVariable
            Long id
    ) {

        return reviewService.findById(id);
    }

    // ==============================
    // Review更新API
    // PUT /api/reviews/{id}
    // ==============================
    @PutMapping("/{id}")
    public void update(

            // Review ID
            @PathVariable
            Long id,

            // 更新内容
            @Valid

            @RequestBody
            ReviewUpdateRequest request
    ) {

        reviewService.update(
                id,
                request);
    }

    // ==============================
    // Review削除API
    // DELETE /api/reviews/{id}
    // ==============================
    @DeleteMapping("/{id}")
    public void delete(

            // Review ID
            @PathVariable
            Long id
    ) {

        reviewService.delete(id);
    }

}