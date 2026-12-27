
package com.hackathon.cms.content.controller;

import com.hackathon.cms.content.exception.GlobalExceptionHandler;
import com.hackathon.cms.content.service.CategoryService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CategoryController.class)
@Import(GlobalExceptionHandler.class)
class CategoryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CategoryService categoryService;

    @Test
    void shouldReturnAllCategories() throws Exception {

        when(categoryService.getAllCategories())
                .thenReturn(List.of());

        mockMvc.perform(get("/categories"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void shouldReturnBadRequestWhenCategoryNameIsMissing()
            throws Exception {

        mockMvc.perform(post("/categories")
                        .contentType("application/json")
                        .content("""
                                {
                                    "categoryName": "",
                                    "description": "Test category"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenUpdateCategoryNameIsMissing()
            throws Exception {

        mockMvc.perform(put("/categories/1")
                        .contentType("application/json")
                        .content("""
                                {
                                    "categoryName": "",
                                    "description": "Updated description"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnNotFoundWhenCategoryDoesNotExist()
            throws Exception {

        when(categoryService.getCategoryById(999L))
                .thenThrow(new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found with ID: 999"
                ));

        mockMvc.perform(get("/categories/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnConflictWhenCategoryNameAlreadyExists()
            throws Exception {

        when(categoryService.createCategory(any()))
                .thenThrow(new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Category name already exists"
                ));

        mockMvc.perform(post("/categories")
                        .contentType("application/json")
                        .content("""
                                {
                                    "categoryName": "Technology",
                                    "description": "Technology articles"
                                }
                                """))
                .andExpect(status().isConflict());
    }
}
