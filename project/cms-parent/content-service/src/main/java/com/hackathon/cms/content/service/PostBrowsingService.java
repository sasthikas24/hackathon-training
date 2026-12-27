
package com.hackathon.cms.content.service;

import com.hackathon.cms.content.entity.Post;
import com.hackathon.cms.content.repository.CategoryRepository;
import com.hackathon.cms.content.repository.PostRepository;
import com.hackathon.cms.content.repository.TagRepository;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PostBrowsingService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    public PostBrowsingService(
            PostRepository postRepository,
            CategoryRepository categoryRepository,
            TagRepository tagRepository
    ) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
    }

    @Cacheable(
            value = "publishedPostsByCategory",
            key = "#categoryId + '-' + #pageable.pageNumber + '-' + #pageable.pageSize"
    )
    @Transactional(readOnly = true)
    public Page<Post> getPublishedPostsByCategory(
            Long categoryId,
            Pageable pageable
    ) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Category not found with ID: " + categoryId
            );
        }

        return postRepository.findPublishedPostsByCategoryId(
                categoryId,
                pageable
        );
    }

    @Cacheable(
            value = "publishedPostsByTag",
            key = "#tagId + '-' + #pageable.pageNumber + '-' + #pageable.pageSize"
    )
    @Transactional(readOnly = true)
    public Page<Post> getPublishedPostsByTag(
            Long tagId,
            Pageable pageable
    ) {
        if (!tagRepository.existsById(tagId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Tag not found with ID: " + tagId
            );
        }

        return postRepository.findPublishedPostsByTagId(
                tagId,
                pageable
        );
    }
}
