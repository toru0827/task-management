# Task Management API

Spring Bootで作成したタスク管理アプリのバックエンドAPIです。ユーザー認証、タスク管理、レビュー管理の基本機能を備えています。

## Features

- ユーザー登録、ログイン、JWT認証
- タスクの作成、更新、取得、削除
- タスクのステータス、優先度管理
- レビュー情報の管理
- Spring SecurityによるAPI保護
- FlywayによるDBマイグレーション
- Swagger UIによるAPI確認

## Tech Stack

- Java 17
- Spring Boot 3.5
- Spring Web
- Spring Data JPA
- Spring Security
- H2 Database
- Flyway
- JWT
- springdoc-openapi
- Maven

## Getting Started

```powershell
git clone https://github.com/toru0827/task-management.git
cd task-management
.\mvnw.cmd spring-boot:run
```

API server:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

## Test

```powershell
.\mvnw.cmd test
```

## Related Repository

Frontend:

```text
https://github.com/toru0827/task-management-front
```

## Notes

ローカル実行ではH2 Databaseを使用します。`data/` 配下のDBファイルはローカル実行時に生成されるため、Git管理対象外にしています。

## Deployment

Renderの無料枠で公開できます。

推奨設定:

```text
Service Type: Web Service
Runtime: Docker
Root Directory: .
Dockerfile Path: ./Dockerfile
```

主な環境変数:

```env
APP_CORS_ALLOWED_ORIGIN_PATTERNS=http://localhost:5173,https://*.vercel.app
APP_JWT_SECRET=32文字以上の任意の秘密文字列
H2_CONSOLE_ENABLED=false
SPRING_JPA_SHOW_SQL=false
```

Renderの無料枠ではアクセスがない時間が続くとスリープし、初回アクセスに時間がかかる場合があります。
