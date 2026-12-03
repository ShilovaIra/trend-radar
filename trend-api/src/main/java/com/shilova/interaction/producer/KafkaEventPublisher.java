package com.shilova.interaction.producer;

import com.shilova.interaction.PostInteractionEvent;
import lombok.AllArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@AllArgsConstructor
@Component
public class KafkaEventPublisher {

    KafkaTemplate<String, PostInteractionEvent> eventKafkaTemplate;

    public CompletableFuture<SendResult<String, PostInteractionEvent>> publish(PostInteractionEvent event) {
        return eventKafkaTemplate.send("post.interactions.v1",
                event.postId().toString(),
                event);
    }
}
