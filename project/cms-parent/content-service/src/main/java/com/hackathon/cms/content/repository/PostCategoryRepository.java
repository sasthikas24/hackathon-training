
package com.hackathon.cms.content.repository;

import com.hackathon.cms.content.entity.PostCategory;
import com.hackathon.cms.content.entity.PostCategoryId;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostCategoryRepository
        extends JpaRepository<PostCategory, PostCategoryId> {

    List<PostCategory> findByPostId(Long postId);

    boolean existsByPostIdAndCategoryId(
            Long postId,
            Long categoryId
    );

    void deleteByPostIdAndCategoryId(
            Long postId,
            Long categoryId
    );

    void deleteByPostId(Long postId);
}
