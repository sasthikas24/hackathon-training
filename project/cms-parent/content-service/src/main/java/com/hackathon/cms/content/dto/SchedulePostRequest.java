
package com.hackathon.cms.content.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record SchedulePostRequest(

        @NotNull(message = "Scheduled date and time are required")
        @Future(message = "Scheduled date and time must be in the future")
        LocalDateTime scheduledAt

) {
}
