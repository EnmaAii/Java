IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='users' AND xtype='U')
CREATE TABLE users (
                       id BIGINT IDENTITY(1,1) PRIMARY KEY,
                       username NVARCHAR(255) UNIQUE NOT NULL,
                       password NVARCHAR(255) NOT NULL
);

IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='tasks' AND xtype='U')
CREATE TABLE tasks (
                       id BIGINT IDENTITY(1,1) PRIMARY KEY,
                       description NVARCHAR(1000) NOT NULL,
                       creation_date DATE NOT NULL,
                       target_date DATE NULL,
                       user_id BIGINT NOT NULL,
                       is_deleted BIT DEFAULT 0,
                       CONSTRAINT fk_tasks_user FOREIGN KEY (user_id) REFERENCES users(id)
);

IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='notifications' AND xtype='U')
CREATE TABLE notifications (
                               id BIGINT IDENTITY(1,1) PRIMARY KEY,
                               message NVARCHAR(1000) NOT NULL,
                               user_id BIGINT NOT NULL,
                               is_read BIT DEFAULT 0,
                               CONSTRAINT fk_notifications_user FOREIGN KEY (user_id) REFERENCES users(id)
);