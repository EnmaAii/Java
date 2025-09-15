INSERT INTO users (username, password) VALUES
                                           ('testuser', 'password123'),
                                           ('admin', 'admin123');

INSERT INTO tasks (description, creation_date, target_date, user_id, is_deleted) VALUES
                                                                                     ('Complete project documentation', GETDATE(), DATEADD(day, 7, GETDATE()), 1, 0),
                                                                                     ('Review code changes', GETDATE(), DATEADD(day, 2, GETDATE()), 1, 0);

INSERT INTO notifications (message, user_id, is_read) VALUES
                                                          ('Welcome to the system!', 1, 0),
                                                          ('Your task is due tomorrow', 1, 1);