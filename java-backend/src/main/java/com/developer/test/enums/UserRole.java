package com.developer.test.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Enum for user role values
 * Provides type safety and case-insensitive parsing
 */
public enum UserRole {
    DEVELOPER("developer"),
    DESIGNER("designer"),
    MANAGER("manager");

    private final String value;

    UserRole(String value) {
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
     * Parses a string to UserRole (case-insensitive)
     * @JsonCreator allows Jackson to deserialize JSON strings to this enum
     *
     * @param value String value to parse
     * @return Corresponding UserRole
     * @throws IllegalArgumentException if value is invalid
     */
    @JsonCreator
    public static UserRole fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Role cannot be null or empty");
        }

        String normalized = value.trim().toLowerCase();

        for (UserRole role : UserRole.values()) {
            if (role.value.equals(normalized)) {
                return role;
            }
        }

        throw new IllegalArgumentException(
            "Invalid role: '" + value + "'. Must be one of: developer, designer, manager"
        );
    }

    /**
     * Returns comma-separated list of valid values
     */
    public static String getValidValues() {
        StringBuilder sb = new StringBuilder();
        for (UserRole role : UserRole.values()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(role.value);
        }
        return sb.toString();
    }
}
