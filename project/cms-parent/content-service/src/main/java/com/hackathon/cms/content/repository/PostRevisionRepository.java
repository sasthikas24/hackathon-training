
package com.hackathon.cms.content.repository;

import com.hackathon.cms.content.entity.PostRevision;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostRevisionRepository
        extends JpaRepository<PostRevision, Long> {

    Optional<PostRevision> findTopByPostIdOrderByRevisionNumberDesc(
            Long postId
    );

    List<PostRevision> findByPostIdOrderByRevisionNumberDesc(
            Long postId
    );
}
