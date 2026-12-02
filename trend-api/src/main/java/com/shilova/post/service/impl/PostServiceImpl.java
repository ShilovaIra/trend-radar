package com.shilova.post.service.impl;

import com.shilova.post.PostMapper;
import com.shilova.post.dto.CreatePostRequest;
import com.shilova.post.dto.PostResponse;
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
        log.debug("Create post.");

        Post post = new Post();
        post.setAuthor(postRequest.author());
        post.setContent(postRequest.content());
        post.setCategory(postRequest.category());
        post.setTitle(postRequest.title());
        post.setCreatedAt(Instant.now());
        post.setUpdatedAt(Instant.now());

        Post createdPost = postRepository.save(post);

        log.info("Post created successfully, id = {}", post.getId());
        return PostMapper.toDto(createdPost);
    }

    public PostResponse getPostById(UUID id) {
        log.debug("getPostById = {}", id);
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
        log.debug("Post with id = {} was found!", id);
        return PostMapper.toDto(post);
    }

    @Transactional(readOnly = true)
    public Page<PostResponse> getPosts(Pageable pageable) {
        return postRepository.findAll(pageable)
                .map(PostMapper::toDto);

    }
}
