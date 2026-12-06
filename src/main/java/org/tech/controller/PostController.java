package org.tech.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tech.dto.request.CreatePostRequest;
import org.tech.dto.response.PostResponse;
import org.tech.entity.enums.Category;
import org.tech.service.PostService;

import java.security.Principal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @RequestBody @Valid CreatePostRequest request,
            Principal principal) {
        PostResponse response = postService.createPost(request, principal.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getMyPost(@PathVariable UUID id, Principal principal) {
        PostResponse response = postService.getPost(id, principal.getName());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMyPost(@PathVariable UUID id, Principal principal) {
        postService.deletePost(id, principal.getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<PostResponse>> getMyPosts(Principal principal) {
        List<PostResponse> response = postService.getPosts(principal.getName());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/period")
    public ResponseEntity<List<PostResponse>> getMyPostsByPeriod(
            Principal principal,
            @RequestParam Instant start,
            @RequestParam Instant end) {
        List<PostResponse> response = postService.getPostsByPeriod(principal.getName(), start, end);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/category")
    public ResponseEntity<List<PostResponse>> getMyPostsByCategory(
            Principal principal,
            @RequestParam Category category) {
        List<PostResponse> response = postService.getPostsByCategory(principal.getName(), category);
        return ResponseEntity.ok(response);
    }
}