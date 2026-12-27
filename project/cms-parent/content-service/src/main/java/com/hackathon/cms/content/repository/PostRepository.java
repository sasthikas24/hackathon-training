
package com.hackathon.cms.content.repository;

import com.hackathon.cms.content.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {

    Page<Post> findAll(Pageable pageable);

    Page<Post> findByStatus(String status, Pageable pageable);

    Optional<Post> findByPostIdAndStatus(Long postId, String status);

    @Query("""
            SELECT p
            FROM Post p
            WHERE p.status = 'PUBLISHED'
            AND p.postId IN (
                SELECT pc.postId
                FROM PostCategory pc
                WHERE pc.categoryId = :categoryId
            )
            """)
    Page<Post> findPublishedPostsByCategoryId(
            @Param("categoryId") Long categoryId,
            Pageable pageable
    );

    @Query("""
            SELECT p
            FROM Post p
            WHERE p.status = 'PUBLISHED'
            AND p.postId IN (
                SELECT pt.postId
                FROM PostTag pt
                WHERE pt.tagId = :tagId
            )
            """)
    Page<Post> findPublishedPostsByTagId(
            @Param("tagId") Long tagId,
            Pageable pageable
    );

    List<Post> findByStatusAndScheduledAtLessThanEqual(
            String status,
            LocalDateTime currentTime
    );

    boolean existsBySlug(String slug);

    boolean existsBySlugAndPostIdNot(String slug, Long postId);
}
