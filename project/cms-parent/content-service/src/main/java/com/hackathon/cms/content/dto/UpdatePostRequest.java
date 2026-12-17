
package com.hackathon.cms.content.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdatePostRequest(

        @NotBlank(message = "Post title is required")
        @Size(max = 255, message = "Title cannot exceed 255 characters")
        String title,

        @NotBlank(message = "Post content is required")
        String content,

        @NotBlank(message = "Post slug is required")
        @Size(max = 255, message = "Slug cannot exceed 255 characters")
        String slug,

        @Size(max = 255, message = "SEO title cannot exceed 255 characters")
        String seoTitle,

        String metaDescription

) {
}
