CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,

                       name VARCHAR(255) NOT NULL,

                       email VARCHAR(255) NOT NULL UNIQUE,

                       password VARCHAR(255) NOT NULL,

                       role VARCHAR(50) NOT NULL,

                       deleted BOOLEAN DEFAULT FALSE,

                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE tasks (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,

                       title VARCHAR(255) NOT NULL,

                       content VARCHAR(1000),

                       status VARCHAR(50) NOT NULL,

                       priority VARCHAR(50) NOT NULL,

                       deleted BOOLEAN DEFAULT FALSE,

                       user_id BIGINT NOT NULL,

                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                       CONSTRAINT fk_tasks_user
                           FOREIGN KEY (user_id)
                               REFERENCES users(id)
);

CREATE TABLE reviews (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,

                         task_id BIGINT NOT NULL,

                         user_id BIGINT NOT NULL,

                         comment VARCHAR(1000),

                         rating INT,

                         deleted BOOLEAN DEFAULT FALSE,

                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                         updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                         CONSTRAINT fk_reviews_task
                             FOREIGN KEY (task_id)
                                 REFERENCES tasks(id),

                         CONSTRAINT fk_reviews_user
                             FOREIGN KEY (user_id)
                                 REFERENCES users(id)
);