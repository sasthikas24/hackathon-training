
package com.hackathon.cms.content.service;

import com.hackathon.cms.content.dto.AssignTagsRequest;
import com.hackathon.cms.content.entity.PostTag;
import com.hackathon.cms.content.entity.Tag;
import com.hackathon.cms.content.repository.PostRepository;
import com.hackathon.cms.content.repository.PostTagRepository;
import com.hackathon.cms.content.repository.TagRepository;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PostTagService {

    private final PostRepository postRepository;
    private final TagRepository tagRepository;
    private final PostTagRepository postTagRepository;

    public PostTagService(
            PostRepository postRepository,
            TagRepository tagRepository,
            PostTagRepository postTagRepository) {

        this.postRepository = postRepository;
        this.tagRepository = tagRepository;
        this.postTagRepository = postTagRepository;
    }

    private void validatePost(Long postId) {
        if (!postRepository.existsById(postId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Post not found with ID: " + postId
            );
        }
    }

    private void validateTag(Long tagId) {
        if (!tagRepository.existsById(tagId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Tag not found with ID: " + tagId
            );
        }
    }

    @Transactional(readOnly = true)
    public List<Tag> getTagsByPostId(Long postId) {

        validatePost(postId);

        List<Long> tagIds = postTagRepository
                .findByPostId(postId)
                .stream()
                .map(PostTag::getTagId)
                .toList();

        return tagRepository.findAllById(tagIds);
    }

    @CacheEvict(value = "publishedPostsByTag", allEntries = true)
    @Transactional
    public List<Tag> assignTags(
            Long postId,
            AssignTagsRequest request) {

        validatePost(postId);

        List<Long> tagIds = request.tagIds()
                .stream()
                .distinct()
                .toList();

        for (Long tagId : tagIds) {
            validateTag(tagId);
        }

        postTagRepository.deleteByPostId(postId);

        List<PostTag> assignments = tagIds.stream()
                .map(tagId -> new PostTag(postId, tagId))
                .toList();

        postTagRepository.saveAll(assignments);

        return tagRepository.findAllById(tagIds);
    }

    @CacheEvict(value = "publishedPostsByTag", allEntries = true)
    @Transactional
    public void addTag(Long postId, Long tagId) {

        validatePost(postId);
        validateTag(tagId);

        if (postTagRepository.existsByPostIdAndTagId(postId, tagId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This tag is already assigned to the post"
            );
        }

        postTagRepository.save(new PostTag(postId, tagId));
    }

    @CacheEvict(value = "publishedPostsByTag", allEntries = true)
    @Transactional
    public void removeTag(Long postId, Long tagId) {

        validatePost(postId);
        validateTag(tagId);

        if (!postTagRepository.existsByPostIdAndTagId(postId, tagId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "This tag is not assigned to the post"
            );
        }

        postTagRepository.deleteByPostIdAndTagId(postId, tagId);
    }
}
