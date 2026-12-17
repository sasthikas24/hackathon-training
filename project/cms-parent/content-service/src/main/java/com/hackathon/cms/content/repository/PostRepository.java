
package com.hackathon.cms.content.repository;

import com.hackathon.cms.content.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByStatusAndScheduledAtLessThanEqual(
            String status,
            LocalDateTime currentTime
    );
}
