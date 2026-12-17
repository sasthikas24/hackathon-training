
package com.hackathon.cms.content.service;

import com.hackathon.cms.content.dto.CreatePostRequest;
import com.hackathon.cms.content.dto.UpdatePostRequest;
import com.hackathon.cms.content.dto.ReviewPostRequest;
import com.hackathon.cms.content.dto.SchedulePostRequest;
import com.hackathon.cms.content.entity.Post;
import com.hackathon.cms.content.repository.PostRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Transactional(readOnly = true)
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Post> getPostById(Long postId) {
        return postRepository.findById(postId);
    }

    @Transactional
    public Post createPost(CreatePostRequest request) {

        Post post = new Post(
                request.title(),
                request.content(),
                request.authorId(),
                request.slug(),
                request.seoTitle(),
                request.metaDescription()
        );

        return postRepository.save(post);
    }

    @Transactional
    public Optional<Post> updatePost(
            Long postId,
            UpdatePostRequest request
    ) {
        return postRepository.findById(postId)
                .map(post -> {
                    post.setTitle(request.title());
                    post.setContent(request.content());
                    post.setSlug(request.slug());
                    post.setSeoTitle(request.seoTitle());
                    post.setMetaDescription(request.metaDescription());

                    return postRepository.save(post);
                });
    }

    @Transactional
    public boolean deletePost(Long postId) {

        if (!postRepository.existsById(postId)) {
            return false;
        }

        postRepository.deleteById(postId);
        return true;
    }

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
