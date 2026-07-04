package com.example.taskmanagement.repository;

import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.entity.TaskStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// Repositoryインターフェース
// DBアクセス担当
//
// JpaRepository継承により以下が利用可能:
//
// save()
// findById()
// findAll()
// delete()
// など
public interface TaskRepository
        extends JpaRepository<Task, Long> {

    // ==============================
    // タスク一覧取得
    // 論理削除されていないデータのみ
    // ==============================
    List<Task> findByDeletedFalse();

    // ==============================
    // タスク一覧取得（ページング対応）
    // 論理削除されていないデータのみ
    // ==============================
    Page<Task> findByDeletedFalse(
            Pageable pageable);

    // ==============================
    // タスク詳細取得
    // id一致
    // かつ論理削除されていないデータ
    // ==============================
    Optional<Task> findByIdAndDeletedFalse(
            Long id);

    // ==============================
    // ステータス別検索
    // かつ論理削除されていないデータ
    // ページング対応
    // ==============================
    Page<Task>
    findByUserIdAndStatusAndDeletedFalse(

            Long userId,

            TaskStatus status,

            Pageable pageable
    );

    // ユーザー別Task検索
    Page<Task> findByUserIdAndDeletedFalse(

            Long userId,

            Pageable pageable
    );

}