package com.shilova.post.dto;

import java.time.Instant;

public record ErrorResponse(
        int status,
        String message,
        Instant date
) {}
