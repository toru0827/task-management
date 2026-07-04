package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.TaskCreateRequest;
import com.example.taskmanagement.dto.TaskResponse;
import com.example.taskmanagement.dto.TaskUpdateRequest;
import com.example.taskmanagement.entity.TaskStatus;
import com.example.taskmanagement.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
// REST API用Controller
// 戻り値はJSONとして返却される
@RequestMapping("/api/tasks")
// このControllerの共通URL
public class TaskController {

    // Service呼び出し用
    private final TaskService taskService;

    // コンストラクタDI
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // ==============================
    // タスク登録API
    // POST /api/tasks
    // ==============================
    @PostMapping
    public void create(

            // リクエストBody受取
            // Validation実行
            @Valid
            @RequestBody
            TaskCreateRequest request
    ) {

        // Serviceへ処理委譲
        taskService.create(request);
    }

    // ==============================
    // タスク一覧取得API
    // GET /api/tasks
    // ==============================
    @GetMapping
    public Page<TaskResponse> findAll(

            // ステータス検索条件
            // 例:
            // ?status=TODO
            // 未指定OK
            @RequestParam(required = false)
            TaskStatus status,

            // ページ番号
            // 0始まり
            @RequestParam(defaultValue = "0")
            int page,

            // 1ページ取得件数
            @RequestParam(defaultValue = "5")
            int size,

            // ソート対象項目
            // 例:
            // ?sortBy=createdAt
            @RequestParam(defaultValue = "createdAt")
            String sortBy,

            // ソート方向
            // asc / desc
            @RequestParam(defaultValue = "desc")
            String direction
    ) {

        // Serviceへ処理委譲
        return taskService.findAll(
                status,
                page,
                size,
                sortBy,
                direction
        );
    }

    // ==============================
    // タスク詳細取得API
    // GET /api/tasks/{id}
    // ==============================
    @GetMapping("/{id}")
    public TaskResponse findById(

            // URLパス変数取得
            // 例:
            // /api/tasks/1
            @PathVariable
            Long id
    ) {

        // Serviceへ処理委譲
        return taskService.findById(id);
    }

    // ==============================
    // タスク更新API
    // PUT /api/tasks/{id}
    // ==============================
    @PutMapping("/{id}")
    public void update(

            // 更新対象ID
            @PathVariable
            Long id,

            // 更新内容
            @RequestBody
            TaskUpdateRequest request
    ) {

        // Serviceへ処理委譲
        taskService.update(id, request);
    }

    // ==============================
    // タスク削除API
    // DELETE /api/tasks/{id}
    // ※論理削除
    // ==============================
    @DeleteMapping("/{id}")
    public void delete(

            // 削除対象ID
            @PathVariable
            Long id
    ) {

        // Serviceへ処理委譲
        taskService.delete(id);
    }
}