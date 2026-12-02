package com.shilova.post.dto;

import jakarta.validation.constraints.NotBlank;

public record CreatePostRequest(
        @NotBlank String title,
        @NotBlank String author,
        @NotBlank String content,
        @NotBlank String category) {}
