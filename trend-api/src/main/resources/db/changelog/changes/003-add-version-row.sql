--liquibase formatted sql

--changeset developer:003

ALTER TABLE post
ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

--rollback ALTER TABLE DROP COLUMN version;