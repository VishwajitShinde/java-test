package com.developer.test.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Enum for task status values
 * Provides type safety and case-insensitive parsing
 */
public enum TaskStatus {
    PENDING("pending"),
    IN_PROGRESS("in-progress"),
    COMPLETED("completed");

    private final String value;

    TaskStatus(String value) {
        this.value = value;
    }

    /**
     * Returns the string value for JSON serialization
     * @JsonValue ensures this value is used when serializing to JSON
     */
    @JsonValue
    public String getValue() {
        return value;
    }

    /**
     * Parses a string to TaskStatus (case-insensitive)
     * @JsonCreator allows Jackson to deserialize JSON strings to this enum
     *
     * @param value String value to parse
     * @return Corresponding TaskStatus
     * @throws IllegalArgumentException if value is invalid
     */
    @JsonCreator
    public static TaskStatus fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Status cannot be null or empty");
        }

        String normalized = value.trim().toLowerCase();

        for (TaskStatus status : TaskStatus.values()) {
            if (status.value.equals(normalized)) {
                return status;
            }
        }

        throw new IllegalArgumentException(
            "Invalid status: '" + value + "'. Must be one of: pending, in-progress, completed"
        );
    }

    /**
     * Returns comma-separated list of valid values
     */
    public static String getValidValues() {
        StringBuilder sb = new StringBuilder();
        for (TaskStatus status : TaskStatus.values()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(status.value);
        }
        return sb.toString();
    }
}
