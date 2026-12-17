
package com.hackathon.cms.content.entity;

import java.io.Serializable;
import java.util.Objects;

public class PostCategoryId implements Serializable {

    private Long postId;
    private Long categoryId;

    public PostCategoryId() {
    }

    public PostCategoryId(Long postId, Long categoryId) {
        this.postId = postId;
        this.categoryId = categoryId;
    }

    public Long getPostId() {
        return postId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof PostCategoryId that)) {
            return false;
        }

        return Objects.equals(postId, that.postId)
                && Objects.equals(categoryId, that.categoryId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(postId, categoryId);
    }
}
