package com.shilova.post.dto;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record PostResponse(
        UUID id,
        String title,
        String content,
        String author,
        String category,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt,
        Long version) {

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PostResponse that = (PostResponse) o;
        return Objects.equals(id, that.id)
                && Objects.equals(title, that.title)
                && Objects.equals(content, that.content)
                && Objects.equals(author, that.author)
                && Objects.equals(category, that.category)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(deletedAt, that.deletedAt)
                && Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, content, author, category,
                createdAt, updatedAt, deletedAt, version);
    }
}
