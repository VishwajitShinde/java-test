package com.developer.test.model;

import com.developer.test.enums.TaskStatus;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Task entity with type-safe status using enum
 */
public class Task {
    @JsonProperty("id")
    private int id;

    @JsonProperty("title")
    private String title;

    @JsonProperty("status")
    private TaskStatus status;

    @JsonProperty("userId")
    private int userId;

    public Task() {
    }

    public Task(int id, String title, TaskStatus status, int userId) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
