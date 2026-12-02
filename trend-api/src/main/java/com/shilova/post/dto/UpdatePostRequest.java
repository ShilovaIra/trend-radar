package com.shilova.post.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdatePostRequest(
        @NotBlank String content,
        @NotBlank String title) {
}
