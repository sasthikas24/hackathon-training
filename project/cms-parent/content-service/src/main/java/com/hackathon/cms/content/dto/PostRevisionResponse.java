
package com.hackathon.cms.content.dto;

import com.hackathon.cms.content.entity.PostRevision;

import java.time.LocalDateTime;

public record PostRevisionResponse(
        Long revisionId,
        Long postId,
        Integer revisionNumber,
        String title,
        String content,
        Long editedBy,
        LocalDateTime createdAt
) {

    public static PostRevisionResponse from(PostRevision revision) {
        return new PostRevisionResponse(
                revision.getRevisionId(),
                revision.getPostId(),
                revision.getRevisionNumber(),
                revision.getTitle(),
                revision.getContent(),
                revision.getEditedBy(),
                revision.getCreatedAt()
        );
    }
}
