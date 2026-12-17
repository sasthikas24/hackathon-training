package com.hackathon.cms.content.service;

import com.hackathon.cms.content.entity.Post;
import com.hackathon.cms.content.repository.PostRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ScheduledPublishingServiceTest {

    @Mock
    private PostRepository postRepository;

    @InjectMocks
    private ScheduledPublishingService scheduledPublishingService;

    private Post createScheduledPost(Long id, String title) {
        Post post = new Post(
                title,
                "Scheduled test content.",
                6L,
                "scheduled-test-" + id,
                "Scheduled SEO Title",
                "Scheduled meta description"
        );

        post.setPostId(id);
        post.setStatus("SCHEDULED");
        post.setScheduledAt(LocalDateTime.now().minusMinutes(1));

        return post;
    }

    @Test
    void automaticallyPublishesScheduledPosts() {

        Post post = createScheduledPost(1L, "Scheduled Article");

        when(postRepository.findByStatusAndScheduledAtLessThanEqual(
                eq("SCHEDULED"),
                any(LocalDateTime.class)
        )).thenReturn(List.of(post));

        scheduledPublishingService.publishScheduledPosts();

        assertEquals("PUBLISHED", post.getStatus());
        assertNotNull(post.getPublishedAt());
        assertNull(post.getScheduledAt());

        verify(postRepository).saveAll(List.of(post));
    }

    @Test
    void publishesMultipleScheduledPosts() {

        Post firstPost = createScheduledPost(1L, "First Article");
        Post secondPost = createScheduledPost(2L, "Second Article");

        List<Post> posts = List.of(firstPost, secondPost);

        when(postRepository.findByStatusAndScheduledAtLessThanEqual(
                eq("SCHEDULED"),
                any(LocalDateTime.class)
        )).thenReturn(posts);

        scheduledPublishingService.publishScheduledPosts();

        assertEquals("PUBLISHED", firstPost.getStatus());
        assertEquals("PUBLISHED", secondPost.getStatus());

        assertNotNull(firstPost.getPublishedAt());
        assertNotNull(secondPost.getPublishedAt());

        assertNull(firstPost.getScheduledAt());
        assertNull(secondPost.getScheduledAt());

        verify(postRepository).saveAll(posts);
    }

    @Test
    void doesNotSaveAnythingWhenNoPostsAreDue() {

        when(postRepository.findByStatusAndScheduledAtLessThanEqual(
                eq("SCHEDULED"),
                any(LocalDateTime.class)
        )).thenReturn(List.of());

        scheduledPublishingService.publishScheduledPosts();

        verify(postRepository, never()).saveAll(any());
    }
}
