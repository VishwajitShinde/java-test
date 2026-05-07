package com.developer.test.exception;

/**
 * Exception thrown when a requested resource is not found
 * Results in HTTP 404 response
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resourceType, int id) {
        super(resourceType + " with ID " + id + " not found");
    }
}
