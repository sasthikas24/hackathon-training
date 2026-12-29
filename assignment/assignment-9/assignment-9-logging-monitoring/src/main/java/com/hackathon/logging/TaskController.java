package com.hackathon.logging;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private static final Logger log = LoggerFactory.getLogger(TaskController.class);
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request) {
        log.info("Task request received");
        String result = taskService.process(request.name());
        return ResponseEntity.ok(new TaskResponse(result));
    }

    public record TaskRequest(@NotBlank(message = "Task name is required")
                              @Size(max = 40, message = "Task name must be at most 40 characters")
                              String name) { }

    public record TaskResponse(String message) { }
}
