package com.copilot.copilot;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Task1Service}.
 * Jira Ticket: SCRUM-1 – Task 1
 */
@ExtendWith(MockitoExtension.class)
class Task1ServiceTest {

    @InjectMocks
    private Task1Service service;

    @Test
    @DisplayName("execute() returns success message for valid input")
    void execute_validInput_returnsSuccessMessage() {
        String result = service.execute("myInput");
        assertNotNull(result);
        assertTrue(result.contains("myInput"));
    }

    @Test
    @DisplayName("execute() throws for null input")
    void execute_nullInput_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.execute(null));
    }

    @Test
    @DisplayName("execute() throws for blank input")
    void execute_blankInput_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.execute("  "));
    }

    @Test
    @DisplayName("validate() returns true for non-blank string")
    void validate_nonBlank_returnsTrue() {
        assertTrue(service.validate("hello"));
    }

    @Test
    @DisplayName("validate() returns false for null")
    void validate_null_returnsFalse() {
        assertFalse(service.validate(null));
    }

    @Test
    @DisplayName("validate() returns false for empty string")
    void validate_empty_returnsFalse() {
        assertFalse(service.validate(""));
    }

    @Test
    @DisplayName("validate() returns false for blank (whitespace) string")
    void validate_blank_returnsFalse() {
        assertFalse(service.validate("   "));
    }
}
