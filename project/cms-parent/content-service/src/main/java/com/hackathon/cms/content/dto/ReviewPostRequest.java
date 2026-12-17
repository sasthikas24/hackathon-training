
package com.hackathon.cms.content.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ReviewPostRequest(

        @NotNull(message = "Editor ID is required")
        Long editorId,

        @Size(max = 1000, message = "Review comments cannot exceed 1000 characters")
        String reviewComments,

        @NotNull(message = "Approval decision is required")
        Boolean approved

) {
}
