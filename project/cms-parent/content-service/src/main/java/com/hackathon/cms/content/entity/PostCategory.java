
package com.hackathon.cms.content.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "post_category")
@IdClass(PostCategoryId.class)
public class PostCategory {

    @Id
    @Column(name = "post_id")
    private Long postId;

    @Id
    @Column(name = "category_id")
    private Long categoryId;

    protected PostCategory() {
    }

    public PostCategory(Long postId, Long categoryId) {
        this.postId = postId;
        this.categoryId = categoryId;
    }

    public Long getPostId() {
        return postId;
    }

    public Long getCategoryId() {
        return categoryId;
    }
}
