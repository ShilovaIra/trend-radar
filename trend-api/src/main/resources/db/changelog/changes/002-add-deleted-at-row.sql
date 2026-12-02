--liquibase formatted sql

--changeset developer:002

ALTER TABLE post
    ADD COLUMN deleted_at TIMESTAMPTZ;

--rollback ALTER TABLE post DROP COLUMN deleted_at;