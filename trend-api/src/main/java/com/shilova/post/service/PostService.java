package com.shilova.post.service;

import com.shilova.post.dto.CreatePostRequest;
import com.shilova.post.dto.PostResponse;
import com.shilova.post.dto.UpdatePostRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface PostService {

    PostResponse createPost(CreatePostRequest postRequest);
    PostResponse getPostById(UUID id);
    Page<PostResponse> getPosts(Pageable pageable);
    PostResponse updatePostById(UUID id, UpdatePostRequest postResponse);
    void deletePostById(UUID id);
}
