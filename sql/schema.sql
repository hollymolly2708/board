CREATE DATABASE board;

CREATE TABLE board (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(20) NOT NULL,
    password VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    views INTEGER DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    deleted BOOLEAN DEFAULT FALSE
);


-- sample data (optional)
INSERT INTO board (title, author, password, content)
VALUES ('First Post', 'Muhammad Fiqri Turham', '1234', 'Finshot is Great Company From South Korea');

