package com.hackathon.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private static final Logger log = LoggerFactory.getLogger(TaskService.class);

    public String process(String taskName) {
        log.info("Processing task");
        if ("fail".equalsIgnoreCase(taskName)) {
            log.error("Task processing failed: simulated service failure");
            throw new IllegalStateException("Task could not be processed");
        }
        log.info("Task processed successfully");
        return "Task '" + taskName + "' processed successfully";
    }
}
