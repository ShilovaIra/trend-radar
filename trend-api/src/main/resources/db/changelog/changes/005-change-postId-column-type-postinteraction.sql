--liquibase formatted sql

--changeset developer:005

ALTER TABLE post_interaction
    ALTER COLUMN post_id TYPE UUID
        USING NULL::UUID;

--rollback ALTER TABLE post_interaction ALTER COLUMN post_id TYPE BIGINT USING NULL::BIGINT;