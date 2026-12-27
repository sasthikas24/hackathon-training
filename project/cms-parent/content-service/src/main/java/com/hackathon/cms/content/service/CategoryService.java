
package com.hackathon.cms.content.service;

import com.hackathon.cms.content.dto.CreateCategoryRequest;
import com.hackathon.cms.content.dto.UpdateCategoryRequest;
import com.hackathon.cms.content.entity.Category;
import com.hackathon.cms.content.repository.CategoryRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    @Transactional(readOnly = true)
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
    @Transactional(readOnly = true)
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found with ID: " + id
                ));
    }

    @Transactional
    public Category createCategory(CreateCategoryRequest request) {

        if (categoryRepository.existsByCategoryNameIgnoreCase(
                request.categoryName().trim())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category name already exists"
            );
        }

        Category category = new Category(
                request.categoryName().trim(),
                request.description()
        );

        return categoryRepository.save(category);
    }

    @Transactional
    public Category updateCategory(
            Long id,
            UpdateCategoryRequest request) {

        Category category = getCategoryById(id);

        boolean nameUsedByAnotherCategory =
                categoryRepository.existsByCategoryNameIgnoreCase(
                        request.categoryName().trim()
                ) &&
                        !category.getCategoryName().equalsIgnoreCase(
                                request.categoryName().trim()
                        );

        if (nameUsedByAnotherCategory) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category name already exists"
            );
        }

        category.setCategoryName(request.categoryName().trim());
        category.setDescription(request.description());

        return categoryRepository.save(category);
    }
    @CacheEvict(value = "publishedPostsByCategory", allEntries = true)
    @Transactional
    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}
