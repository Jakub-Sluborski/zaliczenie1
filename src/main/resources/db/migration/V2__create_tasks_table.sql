CREATE TABLE tasks (
                       id INTEGER PRIMARY KEY AUTOINCREMENT,
                       description VARCHAR(255) NOT NULL,
                       is_completed BOOLEAN NOT NULL DEFAULT 0,
                       user_id INTEGER NOT NULL,
                       FOREIGN KEY (user_id) REFERENCES users(id)
);