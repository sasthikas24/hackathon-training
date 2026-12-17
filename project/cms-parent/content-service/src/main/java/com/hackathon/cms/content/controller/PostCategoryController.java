
package com.hackathon.cms.content.controller;

import com.hackathon.cms.content.dto.AssignCategoriesRequest;
import com.hackathon.cms.content.entity.Category;
import com.hackathon.cms.content.service.PostCategoryService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts/{postId}/categories")
public class PostCategoryController {

    private final PostCategoryService postCategoryService;

    public PostCategoryController(
            PostCategoryService postCategoryService) {
        this.postCategoryService = postCategoryService;
    }

    // Get all categories assigned to a post
    @GetMapping
    public List<Category> getCategories(@PathVariable Long postId) {
        return postCategoryService.getCategoriesByPostId(postId);
    }

    // Replace category assignments
    @PutMapping
    public List<Category> assignCategories(
            @PathVariable Long postId,
            @Valid @RequestBody AssignCategoriesRequest request) {

        return postCategoryService.assignCategories(postId, request);
    }

    // Add one category
    @PostMapping("/{categoryId}")
    @ResponseStatus(HttpStatus.CREATED)
    public String addCategory(
            @PathVariable Long postId,
            @PathVariable Long categoryId) {

        postCategoryService.addCategory(postId, categoryId);

        return "Category assigned successfully";
    }

    // Remove one category
    @DeleteMapping("/{categoryId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeCategory(
            @PathVariable Long postId,
            @PathVariable Long categoryId) {

        postCategoryService.removeCategory(postId, categoryId);
    }
}
