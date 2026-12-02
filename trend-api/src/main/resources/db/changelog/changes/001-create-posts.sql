--liquibase formatted sql

--changeset developer:001

CREATE TABLE post (
                       id UUID PRIMARY KEY,
                       title VARCHAR(255) NOT NULL,
                       content TEXT NOT NULL,
                       author VARCHAR(255) NOT NULL,
                       category VARCHAR(100) NOT NULL,
                       created_at TIMESTAMPTZ NOT NULL,
                       updated_at TIMESTAMPTZ
);

--rollback DROP TABLE post;