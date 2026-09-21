package org.tech.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tech.dto.request.CreatePostRequest;
import org.tech.dto.response.PostResponse;
import org.tech.entity.Post;
import org.tech.entity.enums.Category;
import org.tech.exception.NotFoundException;
import org.tech.mapper.PostMapper;
import org.tech.repository.PostRepository;
import org.tech.service.PostService;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Slf4j
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;

    @Override
    @Transactional
    public PostResponse createPost(CreatePostRequest request) {
        log.debug("Create new post: {}", request);
        Post post = postMapper.toEntity(request);

        log.debug("Saved new post: {}", request);
        return postMapper.toResponse(postRepository.save(post));
    }

    @Override
    @Transactional(readOnly = true)
    public PostResponse getPost(UUID id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Post not found"));
        log.debug("Found post: {}", post.getId());
        return postMapper.toResponse(post);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostResponse> getPosts(String username) {
        return List.of();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostResponse> getPostsByPeriod(String username, Instant start, Instant end) {
        return List.of();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostResponse> getPostsByCategory(String username, Category category) {
        return List.of();
    }
}