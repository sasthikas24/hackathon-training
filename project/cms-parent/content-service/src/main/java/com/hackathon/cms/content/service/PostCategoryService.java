
package com.hackathon.cms.content.service;

import com.hackathon.cms.content.dto.AssignCategoriesRequest;
import com.hackathon.cms.content.entity.Category;
import com.hackathon.cms.content.entity.PostCategory;
import com.hackathon.cms.content.repository.CategoryRepository;
import com.hackathon.cms.content.repository.PostCategoryRepository;
import com.hackathon.cms.content.repository.PostRepository;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PostCategoryService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final PostCategoryRepository postCategoryRepository;

    public PostCategoryService(
            PostRepository postRepository,
            CategoryRepository categoryRepository,
            PostCategoryRepository postCategoryRepository) {

        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.postCategoryRepository = postCategoryRepository;
    }

    private void validatePost(Long postId) {
        if (!postRepository.existsById(postId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Post not found with ID: " + postId
            );
        }
    }

    private Category validateCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found with ID: " + categoryId
                ));
    }

    @Transactional(readOnly = true)
    public List<Category> getCategoriesByPostId(Long postId) {

        validatePost(postId);

        List<Long> categoryIds = postCategoryRepository
                .findByPostId(postId)
                .stream()
                .map(PostCategory::getCategoryId)
                .toList();

        return categoryRepository.findAllById(categoryIds);
    }

    @CacheEvict(value = "publishedPostsByCategory", allEntries = true)
    @Transactional
    public List<Category> assignCategories(
            Long postId,
            AssignCategoriesRequest request) {

        validatePost(postId);

        List<Long> categoryIds = request.categoryIds()
                .stream()
                .distinct()
                .toList();

        for (Long categoryId : categoryIds) {
            validateCategory(categoryId);
        }

        postCategoryRepository.deleteByPostId(postId);

        List<PostCategory> assignments = categoryIds.stream()
                .map(categoryId -> new PostCategory(postId, categoryId))
                .toList();

        postCategoryRepository.saveAll(assignments);

        return categoryRepository.findAllById(categoryIds);
    }

    @CacheEvict(value = "publishedPostsByCategory", allEntries = true)
    @Transactional
    public void addCategory(Long postId, Long categoryId) {

        validatePost(postId);
        validateCategory(categoryId);

        if (postCategoryRepository
                .existsByPostIdAndCategoryId(postId, categoryId)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This category is already assigned to the post"
            );
        }

        postCategoryRepository.save(
                new PostCategory(postId, categoryId)
        );
    }

    @CacheEvict(value = "publishedPostsByCategory", allEntries = true)
    @Transactional
    public void removeCategory(Long postId, Long categoryId) {

        validatePost(postId);
        validateCategory(categoryId);

        if (!postCategoryRepository
                .existsByPostIdAndCategoryId(postId, categoryId)) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "This category is not assigned to the post"
            );
        }

        postCategoryRepository.deleteByPostIdAndCategoryId(
                postId,
                categoryId
        );
    }
}
