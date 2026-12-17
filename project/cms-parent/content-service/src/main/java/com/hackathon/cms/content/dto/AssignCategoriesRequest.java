
package com.hackathon.cms.content.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record AssignCategoriesRequest(

        @NotEmpty(message = "At least one category ID is required")
        List<
                @NotNull(message = "Category ID cannot be null")
                @Positive(message = "Category ID must be positive")
                        Long
                > categoryIds

) {
}
