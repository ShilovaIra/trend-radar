package com.shilova.interaction.service;

import com.shilova.config.exception.PostNotFoundException;
import com.shilova.interaction.InteractionType;
import com.shilova.interaction.PostInteractionEvent;
import com.shilova.interaction.dto.InteractionRequest;
import com.shilova.interaction.entity.PostInteraction;
import com.shilova.interaction.factory.InteractionEventFactory;
import com.shilova.interaction.producer.KafkaEventPublisher;
import com.shilova.interaction.repository.PostInteractionRepository;
import com.shilova.post.repository.PostRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@AllArgsConstructor
public class PostInteractionService {

    private PostInteractionRepository postInteractionRepository;
    private PostRepository postRepository;
    private InteractionEventFactory interactionEventFactory;
    private KafkaEventPublisher kafkaEventPublisher;

    @Transactional
    public void registerView(UUID postId, InteractionRequest request) {
        registerInteraction(postId, request.userId(), InteractionType.VIEW);
    }

    @Transactional
    public void registerLike(UUID postId, InteractionRequest request) {
        registerInteraction(postId, request.userId(), InteractionType.LIKE);
    }

    private void registerInteraction(UUID postId, Long userId,
                                     InteractionType interactionType) {
        validatePostExists(postId);

        PostInteraction interaction = createInteraction(postId, userId, interactionType);
        PostInteraction saved = postInteractionRepository.save(interaction);
        PostInteractionEvent event = interactionEventFactory.create(saved);
        kafkaEventPublisher.publish(event);

    }

    private PostInteraction createInteraction(UUID postId, Long userId,
                                   InteractionType interactionType) {
        PostInteraction postInteraction = new PostInteraction();
        postInteraction.setPostId(postId);
        postInteraction.setUserId(userId);
        postInteraction.setEventId(UUID.randomUUID());
        postInteraction.setInteractionType(interactionType);
        postInteraction.setOccurredAt(Instant.now());
        return postInteraction;
    }

    private void validatePostExists(UUID postId) {
        postRepository.findById(postId)
                .orElseThrow(() -> new PostNotFoundException(postId));
    }
}
