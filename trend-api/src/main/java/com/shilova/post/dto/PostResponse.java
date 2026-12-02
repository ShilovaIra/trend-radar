package com.shilova.post.dto;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record PostResponse(
        UUID id,
        String title,
        String author,
        String category,
        Instant createdAt) {

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PostResponse that = (PostResponse) o;
        return Objects.equals(id, that.id) && Objects.equals(title, that.title) && Objects.equals(author, that.author) && Objects.equals(category, that.category) && Objects.equals(createdAt, that.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, author, category, createdAt);
    }
}
