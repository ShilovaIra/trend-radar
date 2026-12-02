package com.shilova.post;

import com.shilova.post.dto.PostResponse;
import com.shilova.post.entity.Post;

public class PostMapper {

    public static PostResponse toDto(Post post) {
        return new PostResponse(post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getAuthor(),
                post.getCategory(),
                post.getCreatedAt(),
                post.getUpdatedAt(),
                post.getDeletedAt(),
                post.getVersion());
    }

    public static Post toEntity(PostResponse postResponse) {
        return new Post(postResponse.id(),
                postResponse.title(),
                postResponse.content(),
                postResponse.author(),
                postResponse.category(),
                postResponse.createdAt(),
                postResponse.updatedAt(),
                postResponse.deletedAt(),
                postResponse.version());
    }
}
