package com.shilova.interaction;

import java.time.Instant;
import java.util.UUID;

public record PostInteractionEvent(
        UUID eventId,
        UUID postId,
        Long userId,
        InteractionType type,
        Instant occurredAt,
        int schemaVersion) {
}
