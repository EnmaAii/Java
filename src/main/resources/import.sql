CREATE TABLE IF NOT EXISTS users (
                                     id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                     username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS tasks (
                                     id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                     description VARCHAR(1000) NOT NULL,
    creation_date DATE NOT NULL,
    target_date DATE,
    user_id BIGINT NOT NULL,
    is_deleted BOOLEAN DEFAULT FALSE
    );

CREATE TABLE IF NOT EXISTS notifications (
                                             id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                             message VARCHAR(1000) NOT NULL,
    user_id BIGINT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE
    );