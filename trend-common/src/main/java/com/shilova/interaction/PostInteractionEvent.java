package com.shilova.interaction;

import java.time.Instant;
import java.util.UUID;

public record PostInteractionEvent(
        UUID eventId,
        Long postId,
        Long userId,
        InteractionType type,
        Instant occurredAt,
        int schemaVersion) {
}
