
package com.hackathon.cms.content.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdatePostRequest(

        @NotBlank(message = "Post title is required")
        @Size(max = 255, message = "Title cannot exceed 255 characters")
        String title,

        @NotBlank(message = "Post content is required")
        String content,

        @NotBlank(message = "Post slug is required")
        @Size(max = 250, message = "Slug cannot exceed 250 characters")
        @Pattern(
                regexp = "^[a-z0-9]+(?:-[a-z0-9]+)*$",
                message = "Slug must contain lowercase letters, numbers, and single hyphens only"
        )
        String slug,

        @Size(max = 200, message = "SEO title cannot exceed 200 characters")
        String seoTitle,

        @Size(max = 300, message = "Meta description cannot exceed 300 characters")
        String metaDescription,

        @NotNull(message = "Editor ID is required")
        Long editedBy

) {
}
