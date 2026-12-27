
package com.hackathon.cms.content.controller;

import com.hackathon.cms.content.dto.PostResponse;
import com.hackathon.cms.content.service.PostBrowsingService;
import com.hackathon.cms.content.service.PostService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/posts")
public class PostBrowsingController {

    private final PostBrowsingService postBrowsingService;
    private final PostService postService;

    public PostBrowsingController(
            PostBrowsingService postBrowsingService,
            PostService postService
    ) {
        this.postBrowsingService = postBrowsingService;
        this.postService = postService;
    }

    // Retrieve all published posts for readers
    @GetMapping("/published")
    public ResponseEntity<Page<PostResponse>> getPublishedPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        validatePagination(page, size);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("postId").descending()
        );

        Page<PostResponse> posts =
                postService.getPublishedPosts(pageable)
                        .map(PostResponse::from);

        return ResponseEntity.ok(posts);
    }

    // Retrieve one published post by ID
    @GetMapping("/published/{postId}")
    public ResponseEntity<PostResponse> getPublishedPostById(
            @PathVariable Long postId
    ) {
        PostResponse response =
                postService.getPublishedPostById(postId)
                        .map(PostResponse::from)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Published post not found"
                        ));

        return ResponseEntity.ok(response);
    }

    // Retrieve published posts by category
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<Page<PostResponse>> getPostsByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        validatePagination(page, size);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("postId").descending()
        );

        Page<PostResponse> posts =
                postBrowsingService
                        .getPublishedPostsByCategory(categoryId, pageable)
                        .map(PostResponse::from);

        return ResponseEntity.ok(posts);
    }

    // Retrieve published posts by tag
    @GetMapping("/tag/{tagId}")
    public ResponseEntity<Page<PostResponse>> getPostsByTag(
            @PathVariable Long tagId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        validatePagination(page, size);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("postId").descending()
        );

        Page<PostResponse> posts =
                postBrowsingService
                        .getPublishedPostsByTag(tagId, pageable)
                        .map(PostResponse::from);

        return ResponseEntity.ok(posts);
    }

    private void validatePagination(int page, int size) {
        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Page must be non-negative and size must be between 1 and 100"
            );
        }
    }
}
