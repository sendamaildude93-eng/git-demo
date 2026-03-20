package com.copilot.copilot;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Auto-generated service for Jira ticket: SCRUM-1
 * Summary: Task 1
 *
 * TODO: Replace stub implementations with real business logic.
 */
@Service
public class Task1Service {

    private static final Logger log = LoggerFactory.getLogger(Task1Service.class);

    /**
     * Executes the main feature described in SCRUM-1.
     */
    public String execute(String input) {
        if (!validate(input)) {
            throw new IllegalArgumentException("Input must not be null or blank");
        }
        log.info("Executing [SCRUM-1] with input: {}", input);
        // TODO: implement real logic
        return "Feature [SCRUM-1] executed successfully for input: " + input;
    }

    /**
     * Validates the provided input.
     */
    public boolean validate(String input) {
        return input != null && !input.isBlank();
    }
}
