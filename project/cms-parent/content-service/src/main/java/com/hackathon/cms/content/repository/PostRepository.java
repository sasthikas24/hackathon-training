package com.hackathon.cms.content.repository;

import com.hackathon.cms.content.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    Page<Post> findAll(Pageable pageable);

    List<Post> findByStatusAndScheduledAtLessThanEqual(
            String status,
            LocalDateTime currentTime
    );

    boolean existsBySlug(String slug);

    boolean existsBySlugAndPostIdNot(String slug, Long postId);
}