
package com.hackathon.cms.content.controller;

import com.hackathon.cms.content.dto.CreatePostRequest;
import com.hackathon.cms.content.dto.UpdatePostRequest;
import com.hackathon.cms.content.dto.ReviewPostRequest;
import com.hackathon.cms.content.dto.SchedulePostRequest;
import com.hackathon.cms.content.dto.PostResponse;
import com.hackathon.cms.content.dto.PostRevisionResponse;

import com.hackathon.cms.content.entity.Post;
import com.hackathon.cms.content.repository.PostRevisionRepository;
import com.hackathon.cms.content.service.PostService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;
    private final PostRevisionRepository postRevisionRepository;

    public PostController(
            PostService postService,
            PostRevisionRepository postRevisionRepository
    ) {
        this.postService = postService;
        this.postRevisionRepository = postRevisionRepository;
    }

    @GetMapping
    public ResponseEntity<Page<PostResponse>> getAllPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Page must be non-negative and size must be between 1 and 100"
            );
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("postId").descending()
        );

        Page<PostResponse> posts = postService.getAllPosts(pageable)
                .map(PostResponse::from);

        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getPostById(
            @PathVariable Long id
    ) {

        PostResponse response = postService.getPostById(id)
                .map(PostResponse::from)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @Valid @RequestBody CreatePostRequest request
    ) {

        Post createdPost = postService.createPost(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(PostResponse.from(createdPost));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostResponse> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePostRequest request
    ) {

        Post updatedPost = postService.updatePost(id, request)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(PostResponse.from(updatedPost));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(
            @PathVariable Long id
    ) {

        boolean deleted = postService.deletePost(id);

        if (!deleted) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Post not found"
            );
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/submit")
    public ResponseEntity<PostResponse> submitForReview(
            @PathVariable Long id
    ) {

        Post post = postService.submitForReview(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(PostResponse.from(post));
    }

    @PutMapping("/{id}/review")
    public ResponseEntity<PostResponse> reviewPost(
            @PathVariable Long id,
            @Valid @RequestBody ReviewPostRequest request
    ) {

        Post post = postService.reviewPost(id, request)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(PostResponse.from(post));
    }

    @PutMapping("/{id}/schedule")
    public ResponseEntity<PostResponse> schedulePost(
            @PathVariable Long id,
            @Valid @RequestBody SchedulePostRequest request
    ) {

        Post post = postService.schedulePost(id, request)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(PostResponse.from(post));
    }

    @GetMapping("/{id}/revisions")
    public ResponseEntity<List<PostRevisionResponse>> getRevisionHistory(
            @PathVariable Long id
    ) {

        if (postService.getPostById(id).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Post not found"
            );
        }

        List<PostRevisionResponse> revisions =
                postRevisionRepository
                        .findByPostIdOrderByRevisionNumberDesc(id)
                        .stream()
                        .map(PostRevisionResponse::from)
                        .toList();

        return ResponseEntity.ok(revisions);
    }
    @PutMapping("/{id}/return-to-draft")
    public ResponseEntity<PostResponse> returnRejectedPostToDraft(
            @PathVariable Long id
    ) {

        Post post = postService.returnRejectedPostToDraft(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(PostResponse.from(post));
    }
}
