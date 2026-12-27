
package com.hackathon.cms.content.service;

import com.hackathon.cms.content.dto.CreatePostRequest;
import com.hackathon.cms.content.dto.UpdatePostRequest;
import com.hackathon.cms.content.dto.ReviewPostRequest;
import com.hackathon.cms.content.dto.SchedulePostRequest;

import com.hackathon.cms.content.entity.Post;
import com.hackathon.cms.content.entity.PostRevision;

import com.hackathon.cms.content.repository.PostRepository;
import com.hackathon.cms.content.repository.PostRevisionRepository;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final PostRevisionRepository postRevisionRepository;
    private final ContentSanitizer contentSanitizer;

    public PostService(
            PostRepository postRepository,
            PostRevisionRepository postRevisionRepository,
            ContentSanitizer contentSanitizer
    ) {
        this.postRepository = postRepository;
        this.postRevisionRepository = postRevisionRepository;
        this.contentSanitizer = contentSanitizer;
    }

    // Retrieve all posts with pagination
    @Transactional(readOnly = true)
    public Page<Post> getAllPosts(Pageable pageable) {
        return postRepository.findAll(pageable);
    }

    // Retrieve and cache published posts
    @Cacheable(
            value = "publishedPosts",
            key = "#pageable.pageNumber + '-' + #pageable.pageSize"
    )
    @Transactional(readOnly = true)
    public Page<Post> getPublishedPosts(Pageable pageable) {
        return postRepository.findByStatus("PUBLISHED", pageable);
    }

    // Retrieve and cache one published post
    @Cacheable(
            value = "publishedPost",
            key = "#postId"
    )
    @Transactional(readOnly = true)
    public Optional<Post> getPublishedPostById(Long postId) {
        return postRepository.findByPostIdAndStatus(
                postId,
                "PUBLISHED"
        );
    }

    // Retrieve a post by ID
    @Transactional(readOnly = true)
    public Optional<Post> getPostById(Long postId) {
        return postRepository.findById(postId);
    }

    @CacheEvict(
            value = {
                    "publishedPosts",
                    "publishedPost",
                    "publishedPostsByCategory",
                    "publishedPostsByTag"
            },
            allEntries = true
    )

    @Transactional
    public Post createPost(CreatePostRequest request) {

        if (postRepository.existsBySlug(request.slug())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A post with this slug already exists"
            );
        }

        Post post = new Post(
                request.title(),
                contentSanitizer.sanitize(request.content()),
                request.authorId(),
                request.slug(),
                request.seoTitle(),
                request.metaDescription()
        );

        return postRepository.save(post);
    }

    // Update a post and preserve its previous version
    @CacheEvict(
            value = {
                    "publishedPosts",
                    "publishedPost",
                    "publishedPostsByCategory",
                    "publishedPostsByTag"
            },
            allEntries = true
    )

    @Transactional
    public Optional<Post> updatePost(
            Long postId,
            UpdatePostRequest request
    ) {

        return postRepository.findById(postId)
                .map(post -> {

                    if (postRepository.existsBySlugAndPostIdNot(
                            request.slug(), postId)) {

                        throw new ResponseStatusException(
                                HttpStatus.CONFLICT,
                                "Another post already uses this slug"
                        );
                    }

                    int nextRevisionNumber = postRevisionRepository
                            .findTopByPostIdOrderByRevisionNumberDesc(postId)
                            .map(revision ->
                                    revision.getRevisionNumber() + 1
                            )
                            .orElse(1);

                    // Preserve the previous version
                    PostRevision revision = new PostRevision(
                            post.getPostId(),
                            nextRevisionNumber,
                            post.getTitle(),
                            post.getContent(),
                            request.editedBy()
                    );

                    postRevisionRepository.save(revision);

                    // Update with sanitized content
                    post.setTitle(request.title());
                    post.setContent(
                            contentSanitizer.sanitize(request.content())
                    );
                    post.setSlug(request.slug());
                    post.setSeoTitle(request.seoTitle());
                    post.setMetaDescription(request.metaDescription());

                    return postRepository.save(post);
                });
    }

    // Delete a post
    @CacheEvict(
            value = {
                    "publishedPosts",
                    "publishedPost",
                    "publishedPostsByCategory",
                    "publishedPostsByTag"
            },
            allEntries = true
    )

    @Transactional
    public boolean deletePost(Long postId) {

        if (!postRepository.existsById(postId)) {
            return false;
        }

        postRepository.deleteById(postId);
        return true;
    }

    // Submit a draft for editorial review
    @CacheEvict(
            value = {
                    "publishedPosts",
                    "publishedPost",
                    "publishedPostsByCategory",
                    "publishedPostsByTag"
            },
            allEntries = true
    )
    @Transactional
    public Optional<Post> submitForReview(Long postId) {

        return postRepository.findById(postId)
                .map(post -> {

                    if (!"DRAFT".equals(post.getStatus())) {
                        throw new IllegalStateException(
                                "Only DRAFT posts can be submitted for review"
                        );
                    }

                    post.setStatus("PENDING_REVIEW");

                    return postRepository.save(post);
                });
    }
    // Return a rejected post to draft so the author can make corrections
    @CacheEvict(
            value = {
                    "publishedPosts",
                    "publishedPost",
                    "publishedPostsByCategory",
                    "publishedPostsByTag"
            },
            allEntries = true
    )
    @Transactional
    public Optional<Post> returnRejectedPostToDraft(Long postId) {

        return postRepository.findById(postId)
                .map(post -> {

                    if (!"REJECTED".equals(post.getStatus())) {
                        throw new IllegalStateException(
                                "Only REJECTED posts can be returned to DRAFT"
                        );
                    }

                    post.setStatus("DRAFT");

                    return postRepository.save(post);
                });
    }
    // Approve or reject a post
    @CacheEvict(
            value = {
                    "publishedPosts",
                    "publishedPost",
                    "publishedPostsByCategory",
                    "publishedPostsByTag"
            },
            allEntries = true
    )
    @Transactional
    public Optional<Post> reviewPost(
            Long postId,
            ReviewPostRequest request
    ) {

        return postRepository.findById(postId)
                .map(post -> {

                    if (!"PENDING_REVIEW".equals(post.getStatus())) {
                        throw new IllegalStateException(
                                "Only posts pending review can be reviewed"
                        );
                    }

                    post.setReviewedBy(request.editorId());
                    post.setReviewedAt(LocalDateTime.now());
                    post.setReviewComments(request.reviewComments());

                    if (request.approved()) {
                        post.setStatus("PUBLISHED");
                        post.setPublishedAt(LocalDateTime.now());
                    } else {
                        post.setStatus("REJECTED");
                    }

                    return postRepository.save(post);
                });
    }

    // Schedule a post for future publishing
    @CacheEvict(
            value = {
                    "publishedPosts",
                    "publishedPost",
                    "publishedPostsByCategory",
                    "publishedPostsByTag"
            },
            allEntries = true
    )
    @Transactional
    public Optional<Post> schedulePost(
            Long postId,
            SchedulePostRequest request
    ) {

        return postRepository.findById(postId)
                .map(post -> {

                    if (!"PENDING_REVIEW".equals(post.getStatus())) {
                        throw new IllegalStateException(
                                "Only posts pending editorial review can be scheduled."
                        );
                    }

                    post.setStatus("SCHEDULED");
                    post.setScheduledAt(request.scheduledAt());

                    return postRepository.save(post);
                });
    }
}
