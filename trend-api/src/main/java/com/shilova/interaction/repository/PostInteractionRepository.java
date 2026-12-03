package com.shilova.interaction.repository;


import com.shilova.interaction.InteractionType;
import com.shilova.interaction.entity.PostInteraction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PostInteractionRepository extends JpaRepository<PostInteraction, Long> {

    boolean existsByEventId(UUID eventId);

    Optional<PostInteraction> findByEventId(UUID eventId);

    List<PostInteraction> findAllByPostId(UUID postId);

    long countByPostIdAndInteractionType(UUID postId, InteractionType interactionType);

    List<PostInteraction> findAllByPostIdAndOccurredAtAfter(UUID postId, Instant occurredAtAfter);

}

