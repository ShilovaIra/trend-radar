package com.shilova.interaction.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record InteractionRequest(
        @NotNull
        @Positive
        Long userId) {
}
