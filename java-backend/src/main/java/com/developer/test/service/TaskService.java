package com.developer.test.service;

import com.developer.test.dto.request.CreateTaskRequest;
import com.developer.test.dto.request.UpdateTaskRequest;
import com.developer.test.enums.TaskStatus;
import com.developer.test.exception.ResourceNotFoundException;
import com.developer.test.exception.ValidationException;
import com.developer.test.model.Task;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final DataStore dataStore;

    public TaskService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    /**
     * Creates a new task with validation
     *
     * @param request Request DTO containing task details
     * @return Created task with generated ID
     * @throws ValidationException if business validation fails
     */
    public Task createTask(CreateTaskRequest request) {
        // Validate and parse status using enum (throws IllegalArgumentException if invalid)
        TaskStatus taskStatus = TaskStatus.fromString(request.getStatus());

        // Validate userId exists
        if (!dataStore.userExists(request.getUserId())) {
            throw new ValidationException("User with ID " + request.getUserId() + " not found");
        }

        // Generate unique ID
        int id = dataStore.getNextTaskId();

        // Create task object with enum
        Task task = new Task(id, request.getTitle().trim(), taskStatus, request.getUserId());

        // Save to data store
        dataStore.saveTask(task);

        return task;
    }

    /**
     * Updates an existing task (partial update)
     *
     * @param id Task ID to update
     * @param request Request DTO containing fields to update
     * @return Updated task
     * @throws ResourceNotFoundException if task not found
     * @throws ValidationException if validation fails
     */
    public Task updateTask(int id, UpdateTaskRequest request) {
        // Find existing task
        Task task = dataStore.getTaskById(id);

        if (task == null) {
            throw new ResourceNotFoundException("Task", id);
        }

        // Update title if provided
        if (request.getTitle() != null) {
            String trimmedTitle = request.getTitle().trim();
            if (trimmedTitle.isEmpty()) {
                throw new ValidationException("Title cannot be empty or whitespace-only");
            }
            task.setTitle(trimmedTitle);
        }

        // Update status if provided (enum provides automatic validation)
        if (request.getStatus() != null) {
            String trimmedStatus = request.getStatus().trim();
            if (trimmedStatus.isEmpty()) {
                throw new ValidationException("Status cannot be empty or whitespace-only");
            }
            TaskStatus taskStatus = TaskStatus.fromString(trimmedStatus);
            task.setStatus(taskStatus);
        }

        // Update userId if provided
        if (request.getUserId() != null) {
            if (!dataStore.userExists(request.getUserId())) {
                throw new ValidationException("User with ID " + request.getUserId() + " not found");
            }
            task.setUserId(request.getUserId());
        }

        // Task is already in HashMap, changes are automatically persisted
        // (because objects are passed by reference)

        return task;
    }
}
