
package com.hackathon.cms.content.service;

import com.hackathon.cms.content.entity.Post;
import com.hackathon.cms.content.repository.PostRepository;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ScheduledPublishingService {

    private final PostRepository postRepository;

    public ScheduledPublishingService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Scheduled(fixedRate = 60000)
    @CacheEvict(
            value = {
                    "publishedPosts",
                    "publishedPost",
                    "publishedPostsByCategory",
                    "publishedPostsByTag"
            },
            allEntries = true
    )
    @Transactional
    public void publishScheduledPosts() {

        LocalDateTime currentTime = LocalDateTime.now();

        List<Post> posts = postRepository
                .findByStatusAndScheduledAtLessThanEqual(
                        "SCHEDULED",
                        currentTime
                );

        for (Post post : posts) {

            post.setStatus("PUBLISHED");
            post.setPublishedAt(currentTime);
            post.setScheduledAt(null);

            System.out.println(
                    "Automatically published post: "
                            + post.getPostId()
                            + " - "
                            + post.getTitle()
            );
        }

        if (!posts.isEmpty()) {
            postRepository.saveAll(posts);
        }
    }
}
