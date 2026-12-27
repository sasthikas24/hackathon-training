
package com.hackathon.cms.content.controller;

import com.hackathon.cms.content.exception.GlobalExceptionHandler;
import com.hackathon.cms.content.repository.PostRevisionRepository;
import com.hackathon.cms.content.service.PostService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PostController.class)
@Import(GlobalExceptionHandler.class)
class PostControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PostService postService;

    @MockBean
    private PostRevisionRepository postRevisionRepository;

    @Test
    void shouldReturnBadRequestWhenPostTitleIsMissing() throws Exception {

        String request = """
                {
                    "title": "",
                    "content": "Test content",
                    "authorId": 1,
                    "slug": "test-post",
                    "seoTitle": "Test",
                    "metaDescription": "Test description"
                }
                """;

        mockMvc.perform(post("/posts")
                        .contentType("application/json")
                        .content(request))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenSlugIsInvalid() throws Exception {

        String request = """
                {
                    "title": "Test Post",
                    "content": "Test content",
                    "authorId": 1,
                    "slug": "Invalid Slug!",
                    "seoTitle": "Test",
                    "metaDescription": "Test description"
                }
                """;

        mockMvc.perform(post("/posts")
                        .contentType("application/json")
                        .content(request))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenAuthorIdIsMissing() throws Exception {

        String request = """
                {
                    "title": "Test Post",
                    "content": "Test content",
                    "authorId": null,
                    "slug": "test-post"
                }
                """;

        mockMvc.perform(post("/posts")
                        .contentType("application/json")
                        .content(request))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenPageSizeExceedsLimit() throws Exception {

        mockMvc.perform(get("/posts")
                        .param("page", "0")
                        .param("size", "101"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnNotFoundWhenPostDoesNotExist() throws Exception {

        when(postService.getPostById(999L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/posts/999"))
                .andExpect(status().isNotFound());
    }
}
