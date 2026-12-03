package com.shilova.interaction.dto;

import com.shilova.interaction.InteractionType;

import java.time.Instant;
import java.util.UUID;

public record PostInteractionResponse(
        Long id,
        UUID eventId,
        Long postId,
        Long userId,
        InteractionType interactionType,
        Instant occurredAt) {
}
