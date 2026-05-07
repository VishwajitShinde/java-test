package com.developer.test.dto.request;

import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;

/**
 * Request DTO for updating an existing task
 * All fields are optional for partial updates
 *
 * Note: Whitespace-only values are rejected
 * Note: Status is case-insensitive (accepts "pending", "PENDING", "Pending", etc.)
 */
public class UpdateTaskRequest {

    @Size(max = 500, message = "Title must not exceed 500 characters")
    private String title;

    @Size(max = 50, message = "Status must not exceed 50 characters")
    private String status;

    @Positive(message = "User ID must be positive")
    private Integer userId;

    public UpdateTaskRequest() {
    }

    public UpdateTaskRequest(String title, String status, Integer userId) {
        this.title = title;
        this.status = status;
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }
}
