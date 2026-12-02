package com.shilova.post.service.impl;

import com.shilova.post.PostMapper;
import com.shilova.post.dto.CreatePostRequest;
import com.shilova.post.dto.PostResponse;
import com.shilova.post.dto.UpdatePostRequest;
import com.shilova.post.entity.Post;
import com.shilova.config.exception.PostNotFoundException;
import com.shilova.post.repository.PostRepository;
import com.shilova.post.service.PostService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@Slf4j
@AllArgsConstructor
public class PostServiceImpl implements PostService {

    private PostRepository postRepository;

    @Transactional
    public PostResponse createPost(CreatePostRequest postRequest) {
        log.debug("Create post -{} ", postRequest);

        Post post = new Post();
        post.setAuthor(postRequest.author());
        post.setContent(postRequest.content());
        post.setCategory(postRequest.category());
        post.setTitle(postRequest.title());
        post.setCreatedAt(Instant.now());
        post.setUpdatedAt(Instant.now());

        Post createdPost = postRepository.save(post);

        log.info("Post created successfully with id = {}", post.getId());
        return PostMapper.toDto(createdPost);
    }

    @Transactional(readOnly = true)
    public PostResponse getPostById(UUID id) {
        log.debug("Get post by id = {}", id);
        Post post = postRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new PostNotFoundException(id));
        log.debug("Post with id = {} was found", id);
        return PostMapper.toDto(post);
    }

    @Transactional(readOnly = true)
    public Page<PostResponse> getPosts(Pageable pageable) {
        log.debug("Get all posts");
        return postRepository.findAll(pageable)
                .map(PostMapper::toDto);

    }

    @Override
    @Transactional
    public PostResponse updatePostById(UUID id, UpdatePostRequest request) {
        log.debug("Update post by id = {}, request = {}", id, request);
        Post post = findActivePostById(id);
        post.update(request.title(), request.content());
        postRepository.flush();
        log.debug("Post with id = {} updated with fields = {}", id, post);
        return PostMapper.toDto((post));
    }

    @Override
    @Transactional
    public void deletePostById(UUID id) {
        log.debug("Delete post by id = {}", id);
        Post post = findActivePostById(id);
        post.markAsDeleted();
        log.debug("Post with id = {} was deleted", id);
    }

    private Post findActivePostById(UUID id) {
        return postRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new PostNotFoundException(id));
    }
}
