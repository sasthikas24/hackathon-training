
package com.hackathon.cms.content.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "post_revision",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_post_revision",
                        columnNames = {"post_id", "revision_number"}
                )
        }
)
public class PostRevision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "revision_id")
    private Long revisionId;

    @Column(name = "post_id", nullable = false)
    private Long postId;

    @Column(name = "revision_number", nullable = false)
    private Integer revisionNumber;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "edited_by", nullable = false)
    private Long editedBy;

    @Column(
            name = "created_at",
            insertable = false,
            updatable = false
    )
    private LocalDateTime createdAt;

    protected PostRevision() {
    }

    public PostRevision(
            Long postId,
            Integer revisionNumber,
            String title,
            String content,
            Long editedBy
    ) {
        this.postId = postId;
        this.revisionNumber = revisionNumber;
        this.title = title;
        this.content = content;
        this.editedBy = editedBy;
    }

    public Long getRevisionId() {
        return revisionId;
    }

    public Long getPostId() {
        return postId;
    }

    public Integer getRevisionNumber() {
        return revisionNumber;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Long getEditedBy() {
        return editedBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
