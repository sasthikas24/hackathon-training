
package com.hackathon.cms.content.dto;

import com.hackathon.cms.content.entity.Post;

import java.time.LocalDateTime;

public record PostResponse(

        Long postId,
        String title,
        String content,
        String status,
        Long authorId,
        String slug,
        String seoTitle,
        String metaDescription,
        LocalDateTime scheduledAt,
        Long reviewedBy,
        LocalDateTime reviewedAt,
        String reviewComments,
        LocalDateTime publishedAt

) {

    public static PostResponse from(Post post) {

        return new PostResponse(
                post.getPostId(),
                post.getTitle(),
                post.getContent(),
                post.getStatus(),
                post.getAuthorId(),
                post.getSlug(),
                post.getSeoTitle(),
                post.getMetaDescription(),
                post.getScheduledAt(),
                post.getReviewedBy(),
                post.getReviewedAt(),
                post.getReviewComments(),
                post.getPublishedAt()
        );
    }
}
