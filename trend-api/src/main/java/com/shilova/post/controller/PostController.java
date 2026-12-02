package com.shilova.post.controller;

import com.shilova.post.dto.CreatePostRequest;
import com.shilova.post.dto.PostResponse;
import com.shilova.post.dto.UpdatePostRequest;
import com.shilova.post.service.PostService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("api/posts")
@AllArgsConstructor
@Slf4j
public class PostController {

    private PostService postService;

    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @Valid @RequestBody CreatePostRequest request) {

        log.debug("Received request to create post");

        PostResponse response = postService.createPost(request);

        return ResponseEntity
                .created(URI.create("/api/posts/" + response.id()))
                .body(response);
    }

    @GetMapping
    public ResponseEntity<Page<PostResponse>> getPosts(
            @PageableDefault(size = 20, sort = "createdAt")
            Pageable pageable) {
        log.debug("Received request to get posts, page={}",
                pageable.getPageNumber());
        return ResponseEntity.ok(postService.getPosts(pageable));

    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getPost(@PathVariable UUID id) {
        log.debug("Received request to get post by id={}", id);
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostResponse> updatePost(@PathVariable UUID id,
                                                   @Valid @RequestBody UpdatePostRequest request) {
        log.debug("Received request to update post by id={} with body -{}", id, request.toString());
        return ResponseEntity.ok(postService.updatePostById(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable UUID id) {
        log.debug("Received request to delete post by id={}", id);
        return ResponseEntity.noContent().build();
    }
}
