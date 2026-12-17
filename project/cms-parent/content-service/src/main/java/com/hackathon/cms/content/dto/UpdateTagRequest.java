
package com.hackathon.cms.content.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateTagRequest(

        @NotBlank(message = "Tag name is required")
        @Size(max = 100, message = "Tag name cannot exceed 100 characters")
        String tagName

) {
}
