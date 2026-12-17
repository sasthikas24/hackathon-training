
package com.hackathon.cms.content.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record AssignTagsRequest(

        @NotEmpty(message = "At least one tag ID is required")
        List<
                @NotNull(message = "Tag ID cannot be null")
                @Positive(message = "Tag ID must be positive")
                        Long
                > tagIds

) {
}
