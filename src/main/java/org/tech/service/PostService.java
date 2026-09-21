package org.tech.service;

import org.tech.dto.request.CreatePostRequest;
import org.tech.dto.response.PostResponse;
import org.tech.entity.enums.Category;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface PostService {
    PostResponse createPost(CreatePostRequest request);
    PostResponse getPost(UUID id);
    List<PostResponse> getPosts(String username);
    List<PostResponse> getPostsByPeriod(String username ,Instant start, Instant end);
    List<PostResponse> getPostsByCategory(String username ,Category category);
}