package com.shilova.interaction.factory;

import com.shilova.interaction.PostInteractionEvent;
import com.shilova.interaction.entity.PostInteraction;
import org.springframework.stereotype.Component;

@Component
public class InteractionEventFactory {

    public PostInteractionEvent create(PostInteraction postInteraction) {
        return new PostInteractionEvent(postInteraction.getEventId(),
                postInteraction.getPostId(),
                postInteraction.getUserId(),
                postInteraction.getInteractionType(),
                postInteraction.getOccurredAt(),
                1);
    }
}
