package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.ReviewResponse;
import com.example.taskmanagement.dto.TaskCreateRequest;
import com.example.taskmanagement.dto.TaskResponse;
import com.example.taskmanagement.dto.TaskUpdateRequest;
import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.entity.TaskStatus;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.repository.ReviewRepository;
import com.example.taskmanagement.repository.TaskRepository;

import com.example.taskmanagement.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

@Service
public class TaskService {

    // Repository呼び出し用
    private final TaskRepository taskRepository;

    private final UserRepository userRepository;

    // Review Repository
    private final ReviewRepository reviewRepository;

    // コンストラクタDI
    public TaskService(
            TaskRepository taskRepository,
            UserRepository userRepository,
            ReviewRepository reviewRepository
    ) {

        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.reviewRepository = reviewRepository;
    }

    // ==============================
    // タスク登録
    // ==============================
    // タスク登録
    public void create(TaskCreateRequest request) {


        // ログインユーザー取得
        Authentication authentication =

                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email =
                authentication.getName();

        // ユーザー取得
        User user =
                userRepository
                        .findByEmailAndDeletedFalse(
                                email
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                ));

        // Task生成
        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setContent(request.getContent());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setUser(user);

        // 担当者設定
        task.setUser(user);

        // DB保存
        taskRepository.save(task);
    }

    // ==============================
    // タスク一覧取得
    // ==============================
    // タスク一覧取得
    public Page<TaskResponse> findAll(

            TaskStatus status,

            int page,

            int size,

            String sortBy,

            String direction
    ) {

        // ==============================
        // ソート条件生成
        // ==============================
        Sort sort = Sort.by(

                // asc / desc
                Sort.Direction.fromString(
                        direction
                ),

                // ソート対象
                sortBy
        );

        // ==============================
        // Pageable生成
        // ==============================
        Pageable pageable =
                PageRequest.of(

                        page,

                        size,

                        sort
                );

        // ==============================
        // ログインユーザー取得
        // ==============================
        Authentication authentication =

                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        // JWTからemail取得
        String email =
                authentication.getName();

        // ==============================
        // User取得
        // ==============================
        User user =
                userRepository
                        .findByEmailAndDeletedFalse(
                                email
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                ));

        // ==============================
        // DB検索
        // ==============================
        Page<Task> taskPage;

        // status指定なし
        if (status == null) {

            // 自分のTaskのみ
            taskPage =
                    taskRepository
                            .findByUserIdAndDeletedFalse(

                                    user.getId(),

                                    pageable
                            );

        } else {

            // status条件付き
            taskPage =
                    taskRepository
                            .findByUserIdAndStatusAndDeletedFalse(

                                    user.getId(),

                                    status,

                                    pageable
                            );
        }

        // ==============================
        // Entity → DTO変換
        // ==============================
        return taskPage.map(
                this::toResponse
        );
    }

    // ==============================
    // タスク詳細取得
    // ==============================
    public TaskResponse findById(Long id) {

        // 論理削除されていないタスク取得
        Task task = taskRepository
                .findByIdAndDeletedFalse(id)

                // データなし時例外
                .orElseThrow(() ->
                        new RuntimeException("Task not found"));

        // Entity → DTO変換
        return toResponse(task);
    }

    // ==============================
    // タスク更新
    // ==============================
    public void update(

            Long id,

            TaskUpdateRequest request
    ) {

        // 自分のTaskのみ取得
        Task task =
                getOwnedTask(id);

        // 更新
        task.setTitle(
                request.getTitle());

        task.setContent(
                request.getContent());

        task.setStatus(
                request.getStatus());

        task.setPriority(
                request.getPriority());

        // user変更しない
        // task.setUser(...);

        // DB更新
        taskRepository.save(task);
    }

    // ==============================
    // タスク削除（論理削除）
    // ==============================
    public void delete(
            Long id
    ) {

        // 自分のTaskのみ取得
        Task task =
                getOwnedTask(id);

        // 論理削除
        task.setDeleted(true);

        taskRepository.save(task);
    }

    // ==============================
    // Task取得 + 所有者チェック
    // ==============================
    private Task getOwnedTask(
            Long taskId
    ) {

        // Task取得
        Task task =
                taskRepository
                        .findByIdAndDeletedFalse(
                                taskId
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Task not found"
                                ));

        // ログインユーザー取得
        Authentication authentication =

                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        // JWTからemail取得
        String email =
                authentication.getName();

        // User取得
        User user =
                userRepository
                        .findByEmailAndDeletedFalse(
                                email
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                ));

        // ADMIN判定
        boolean isAdmin =

                authentication
                        .getAuthorities()
                        .stream()
                        .anyMatch(authority ->

                                authority.getAuthority()
                                        .equals("ROLE_ADMIN")
                        );

        // 所有者チェック
        if (!isAdmin &&
                !task.getUser().getId()
                        .equals(user.getId())) {

            throw new RuntimeException(
                    "Forbidden"
            );
        }

        return task;
    }

    // ==============================
    // Entity → DTO変換
    // ==============================
    private TaskResponse toResponse(Task task) {

        // Task Response DTO生成
        TaskResponse response =
                new TaskResponse();

        // ==============================
        // Review一覧取得
        // ==============================
        List<ReviewResponse> reviews =
                reviewRepository
                        .findByTaskIdAndDeletedFalse(
                                task.getId()
                        )
                        .stream()
                        .map(review -> {

                            // Review Response DTO生成
                            ReviewResponse reviewResponse =
                                    new ReviewResponse();

                            // Review値設定
                            reviewResponse.setId(
                                    review.getId());

                            reviewResponse.setComment(
                                    review.getComment());

                            reviewResponse.setReviewerName(
                                    review.getReviewerName());

                            reviewResponse.setTaskId(
                                    task.getId());

                            // ReviewResponse返却
                            return reviewResponse;
                        })
                        .toList();

        // ==============================
        // Task情報設定
        // ==============================
        response.setId(task.getId());

        response.setTitle(task.getTitle());

        response.setContent(task.getContent());

        response.setStatus(task.getStatus());

        response.setPriority(task.getPriority());

        // Review一覧設定
        response.setReviews(reviews);

        // 担当者名設定
        // null対策
        if (task.getUser() != null) {

            response.setUserName(
                    task.getUser().getName()
            );
        }

        return response;
    }

}