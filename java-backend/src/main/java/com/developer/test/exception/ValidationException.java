package com.developer.test.exception;

/**
 * Exception thrown when business validation fails
 * Results in HTTP 400 response
 */
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }
}
