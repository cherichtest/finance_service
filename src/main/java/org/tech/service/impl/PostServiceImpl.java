package org.tech.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tech.dto.request.CreatePostRequest;
import org.tech.dto.response.PostResponse;
import org.tech.entity.Post;
import org.tech.entity.UserApp;
import org.tech.entity.enums.Category;
import org.tech.exception.NotFoundException;
import org.tech.mapper.PostMapper;
import org.tech.repository.PostRepository;
import org.tech.repository.UserAppRepository;
import org.tech.service.PostService;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Slf4j
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserAppRepository userAppRepository;
    private final PostMapper postMapper;

    @Override
    @Transactional
    public PostResponse createPost(CreatePostRequest request, String username) {
        log.debug("Create new post for user: {}, request: {}", username, request);

        UserApp user = userAppRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found: " + username));

        Post post = postMapper.toEntity(request);
        post.setUser(user);

        Post savedPost = postRepository.save(post);
        log.debug("Saved new post with id: {}", savedPost.getId());
        return postMapper.toResponse(savedPost);
    }

    @Override
    @Transactional(readOnly = true)
    public PostResponse getPost(UUID id, String username) {
        log.debug("Fetching post id: {} for user: {}", id, username);
        Post post = postRepository.findByIdAndUserUsername(id, username)
                .orElseThrow(() -> new NotFoundException("Post not found or access denied"));
        return postMapper.toResponse(post);
    }

    @Override
    @Transactional
    public void deletePost(UUID id, String username) {
        log.debug("Deleting post id: {} for user: {}", id, username);
        Post post = postRepository.findByIdAndUserUsername(id, username)
                .orElseThrow(() -> new NotFoundException("Post not found or access denied"));
        postRepository.delete(post);
        log.debug("Post successfully deleted: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostResponse> getPosts(String username) {
        log.debug("Fetching all posts for username: {}", username);
        return postRepository.findByUserUsername(username).stream()
                .map(postMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostResponse> getPostsByPeriod(String username, Instant start, Instant end) {
        log.debug("Fetching posts for username: {} between {} and {}", username, start, end);
        return postRepository.findByUserUsernameAndCreatedAtBetween(username, start, end).stream()
                .map(postMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostResponse> getPostsByCategory(String username, Category category) {
        log.debug("Fetching posts for username: {} by category: {}", username, category);
        return postRepository.findByUserUsernameAndCategory(username, category).stream()
                .map(postMapper::toResponse)
                .toList();
    }
}