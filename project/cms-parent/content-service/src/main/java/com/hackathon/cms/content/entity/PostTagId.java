
package com.hackathon.cms.content.entity;

import java.io.Serializable;
import java.util.Objects;

public class PostTagId implements Serializable {

    private Long postId;
    private Long tagId;

    public PostTagId() {
    }

    public PostTagId(Long postId, Long tagId) {
        this.postId = postId;
        this.tagId = tagId;
    }

    public Long getPostId() {
        return postId;
    }

    public Long getTagId() {
        return tagId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof PostTagId that)) {
            return false;
        }

        return Objects.equals(postId, that.postId)
                && Objects.equals(tagId, that.tagId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(postId, tagId);
    }
}
