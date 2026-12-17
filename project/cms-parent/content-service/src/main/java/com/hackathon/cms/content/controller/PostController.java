
package com.hackathon.cms.content.controller;

import com.hackathon.cms.content.dto.CreatePostRequest;
import com.hackathon.cms.content.dto.UpdatePostRequest;
import com.hackathon.cms.content.dto.ReviewPostRequest;
import com.hackathon.cms.content.dto.SchedulePostRequest;
import com.hackathon.cms.content.entity.Post;
import com.hackathon.cms.content.service.PostService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
        return postService.getPostById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));
    }

    @PostMapping
    public ResponseEntity<Post> createPost(
            @Valid @RequestBody CreatePostRequest request
    ) {
        Post createdPost = postService.createPost(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdPost);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePostRequest request
    ) {
        Post updatedPost = postService.updatePost(id, request)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(updatedPost);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {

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
    public ResponseEntity<Post> submitForReview(
            @PathVariable Long id
    ) {
        Post post = postService.submitForReview(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(post);
    }

    @PutMapping("/{id}/review")
    public ResponseEntity<Post> reviewPost(
            @PathVariable Long id,
            @Valid @RequestBody ReviewPostRequest request
    ) {
        Post post = postService.reviewPost(id, request)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(post);
    }

    @PutMapping("/{id}/schedule")
    public ResponseEntity<Post> schedulePost(
            @PathVariable Long id,
            @Valid @RequestBody SchedulePostRequest request
    ) {
        Post post = postService.schedulePost(id, request)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Post not found"
                ));

        return ResponseEntity.ok(post);
    }
}
