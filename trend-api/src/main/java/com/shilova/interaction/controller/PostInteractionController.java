package com.shilova.interaction.controller;


import com.shilova.interaction.dto.InteractionRequest;
import com.shilova.interaction.service.PostInteractionService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api/posts/{postId}")
@AllArgsConstructor
public class PostInteractionController {

    private PostInteractionService postInteractionService;

    @PostMapping("/views")
    public ResponseEntity<Void> registerView(@PathVariable UUID postId,
                                             @Valid @RequestBody InteractionRequest request) {
        postInteractionService.registerView(postId, request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @PostMapping("/likes")
    public ResponseEntity<Void> registerLike(@PathVariable UUID postId,
                                             @Valid @RequestBody InteractionRequest request) {
        postInteractionService.registerLike(postId, request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}
