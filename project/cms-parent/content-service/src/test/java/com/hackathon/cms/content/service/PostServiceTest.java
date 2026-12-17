
package com.hackathon.cms.content.service;

import com.hackathon.cms.content.dto.ReviewPostRequest;
import com.hackathon.cms.content.dto.SchedulePostRequest;
import com.hackathon.cms.content.dto.UpdatePostRequest;

import com.hackathon.cms.content.entity.Post;
import com.hackathon.cms.content.entity.PostRevision;

import com.hackathon.cms.content.repository.PostRepository;
import com.hackathon.cms.content.repository.PostRevisionRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.hackathon.cms.content.dto.CreatePostRequest;
import org.springframework.web.server.ResponseStatusException;
import static org.mockito.ArgumentMatchers.anyString;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private PostRevisionRepository postRevisionRepository;

    @Mock
    private ContentSanitizer contentSanitizer;

    @InjectMocks
    private PostService postService;

    private Post createTestPost(String status) {

        Post post = new Post(
                "Test Article",
                "This is test content.",
                6L,
                "test-article",
                "Test SEO Title",
                "Test meta description"
        );

        post.setPostId(1L);
        post.setStatus(status);

        return post;
    }

    @Test
    void updatePostSavesPreviousVersionAsRevision() {

        Post post = createTestPost("DRAFT");

        UpdatePostRequest request = new UpdatePostRequest(
                "Updated Article",
                "Updated article content.",
                "updated-article",
                "Updated SEO Title",
                "Updated meta description",
                4L
        );

        when(contentSanitizer.sanitize(any(String.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(postRepository.findById(1L))
                .thenReturn(Optional.of(post));

        when(postRevisionRepository
                .findTopByPostIdOrderByRevisionNumberDesc(1L))
                .thenReturn(Optional.empty());

        when(postRevisionRepository.save(any(PostRevision.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        when(postRepository.save(any(Post.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Optional<Post> result = postService.updatePost(1L, request);

        assertTrue(result.isPresent());

        // Verify the new post content.
        assertEquals("Updated Article", result.get().getTitle());
        assertEquals(
                "Updated article content.",
                result.get().getContent()
        );

        // Verify the previous version was saved as revision 1.
        verify(postRevisionRepository).save(argThat(revision ->
                revision.getPostId().equals(1L)
                        && revision.getRevisionNumber().equals(1)
                        && revision.getTitle().equals("Test Article")
                        && revision.getContent().equals("This is test content.")
                        && revision.getEditedBy().equals(4L)
        ));

        verify(postRepository).save(post);
    }

    @Test
    void submitDraftForReviewSuccessfully() {

        Post post = createTestPost("DRAFT");

        when(postRepository.findById(1L))
                .thenReturn(Optional.of(post));

        when(postRepository.save(any(Post.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Optional<Post> result = postService.submitForReview(1L);

        assertTrue(result.isPresent());
        assertEquals("PENDING_REVIEW", result.get().getStatus());

        verify(postRepository).save(post);
    }

    @Test
    void cannotSubmitPostThatIsNotDraft() {

        Post post = createTestPost("PENDING_REVIEW");

        when(postRepository.findById(1L))
                .thenReturn(Optional.of(post));

        assertThrows(
                IllegalStateException.class,
                () -> postService.submitForReview(1L)
        );

        verify(postRepository, never()).save(any(Post.class));
    }

    @Test
    void submitReturnsEmptyWhenPostDoesNotExist() {

        when(postRepository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<Post> result = postService.submitForReview(99L);

        assertTrue(result.isEmpty());

        verify(postRepository, never()).save(any(Post.class));
    }

    @Test
    void approvePostSuccessfully() {

        Post post = createTestPost("PENDING_REVIEW");

        ReviewPostRequest request = new ReviewPostRequest(
                4L,
                "Reviewed and approved.",
                true
        );

        when(postRepository.findById(1L))
                .thenReturn(Optional.of(post));

        when(postRepository.save(any(Post.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Optional<Post> result = postService.reviewPost(1L, request);

        assertTrue(result.isPresent());

        Post reviewedPost = result.get();

        assertEquals("PUBLISHED", reviewedPost.getStatus());
        assertEquals(4L, reviewedPost.getReviewedBy());
        assertEquals(
                "Reviewed and approved.",
                reviewedPost.getReviewComments()
        );
        assertNotNull(reviewedPost.getReviewedAt());
        assertNotNull(reviewedPost.getPublishedAt());

        verify(postRepository).save(post);
    }

    @Test
    void rejectPostSuccessfully() {

        Post post = createTestPost("PENDING_REVIEW");

        ReviewPostRequest request = new ReviewPostRequest(
                4L,
                "Please improve the article.",
                false
        );

        when(postRepository.findById(1L))
                .thenReturn(Optional.of(post));

        when(postRepository.save(any(Post.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Optional<Post> result = postService.reviewPost(1L, request);

        assertTrue(result.isPresent());

        Post reviewedPost = result.get();

        assertEquals("REJECTED", reviewedPost.getStatus());
        assertEquals(4L, reviewedPost.getReviewedBy());
        assertEquals(
                "Please improve the article.",
                reviewedPost.getReviewComments()
        );
        assertNotNull(reviewedPost.getReviewedAt());
        assertNull(reviewedPost.getPublishedAt());

        verify(postRepository).save(post);
    }

    @Test
    void cannotReviewPostThatIsNotPendingReview() {

        Post post = createTestPost("DRAFT");

        ReviewPostRequest request = new ReviewPostRequest(
                4L,
                "Review attempt.",
                true
        );

        when(postRepository.findById(1L))
                .thenReturn(Optional.of(post));

        assertThrows(
                IllegalStateException.class,
                () -> postService.reviewPost(1L, request)
        );

        verify(postRepository, never()).save(any(Post.class));
    }

    @Test
    void reviewReturnsEmptyWhenPostDoesNotExist() {

        ReviewPostRequest request = new ReviewPostRequest(
                4L,
                "Review attempt.",
                true
        );

        when(postRepository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<Post> result = postService.reviewPost(99L, request);

        assertTrue(result.isEmpty());

        verify(postRepository, never()).save(any(Post.class));
    }

    @Test
    void schedulePendingReviewPostSuccessfully() {

        Post post = createTestPost("PENDING_REVIEW");

        LocalDateTime scheduledTime = LocalDateTime.now().plusDays(1);

        SchedulePostRequest request =
                new SchedulePostRequest(scheduledTime);

        when(postRepository.findById(1L))
                .thenReturn(Optional.of(post));

        when(postRepository.save(any(Post.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Optional<Post> result = postService.schedulePost(1L, request);

        assertTrue(result.isPresent());
        assertEquals("SCHEDULED", result.get().getStatus());
        assertEquals(scheduledTime, result.get().getScheduledAt());

        verify(postRepository).save(post);
    }

    @Test
    void cannotSchedulePostThatIsNotPendingReview() {

        Post post = createTestPost("DRAFT");

        SchedulePostRequest request =
                new SchedulePostRequest(LocalDateTime.now().plusDays(1));

        when(postRepository.findById(1L))
                .thenReturn(Optional.of(post));

        assertThrows(
                IllegalStateException.class,
                () -> postService.schedulePost(1L, request)
        );

        verify(postRepository, never()).save(any(Post.class));
    }

    @Test
    void scheduleReturnsEmptyWhenPostDoesNotExist() {

        SchedulePostRequest request =
                new SchedulePostRequest(LocalDateTime.now().plusDays(1));

        when(postRepository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<Post> result = postService.schedulePost(99L, request);

        assertTrue(result.isEmpty());

        verify(postRepository, never()).save(any(Post.class));
    }
    @Test
    void createPostRejectsDuplicateSlug() {

        CreatePostRequest request = new CreatePostRequest(
                "Test Article",
                "Test content",
                6L,
                "test-article",
                "Test SEO Title",
                "Test description"
        );

        when(postRepository.existsBySlug("test-article"))
                .thenReturn(true);

        assertThrows(
                ResponseStatusException.class,
                () -> postService.createPost(request)
        );

        verify(postRepository, never()).save(any(Post.class));
        verify(contentSanitizer, never()).sanitize(anyString());
    }

    @Test
    void updatePostRejectsSlugUsedByAnotherPost() {

        Post post = createTestPost("DRAFT");

        UpdatePostRequest request = new UpdatePostRequest(
                "Updated Article",
                "Updated content",
                "another-post-slug",
                "Updated SEO",
                "Updated description",
                4L
        );

        when(postRepository.findById(1L))
                .thenReturn(Optional.of(post));

        when(postRepository.existsBySlugAndPostIdNot(
                "another-post-slug", 1L
        )).thenReturn(true);

        assertThrows(
                ResponseStatusException.class,
                () -> postService.updatePost(1L, request)
        );

        verify(postRevisionRepository, never()).save(any(PostRevision.class));
        verify(postRepository, never()).save(any(Post.class));
    }
}
