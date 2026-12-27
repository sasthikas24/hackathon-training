
package com.hackathon.cms.content.controller;

import com.hackathon.cms.content.entity.Category;
import com.hackathon.cms.content.repository.CategoryRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CategoryFullIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @BeforeEach
    void cleanDatabase() {
        categoryRepository.deleteAll();
    }

    @Test
    void shouldCreateAndRetrieveCategory() throws Exception {

        mockMvc.perform(post("/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "categoryName": "Integration Testing",
                                    "description": "Testing complete application flow"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.categoryName")
                        .value("Integration Testing"));

        mockMvc.perform(get("/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].categoryName")
                        .value("Integration Testing"));
    }

    @Test
    void shouldPersistCategoryInDatabase() throws Exception {

        mockMvc.perform(post("/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "categoryName": "Database Testing",
                                    "description": "H2 database verification"
                                }
                                """))
                .andExpect(status().isCreated());

        Category savedCategory =
                categoryRepository.findAll().stream()
                        .filter(category -> category.getCategoryName()
                                .equals("Database Testing"))
                        .findFirst()
                        .orElseThrow();

        org.junit.jupiter.api.Assertions.assertEquals(
                "H2 database verification",
                savedCategory.getDescription()
        );
    }
}
