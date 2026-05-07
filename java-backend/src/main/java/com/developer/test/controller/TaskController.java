package com.developer.test.controller;

import com.developer.test.dto.TasksResponse;
import com.developer.test.dto.request.CreateTaskRequest;
import com.developer.test.dto.request.UpdateTaskRequest;
import com.developer.test.model.Task;
import com.developer.test.service.DataStore;
import com.developer.test.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

/**
 * REST controller for task management
 * All exceptions are handled by GlobalExceptionHandler
 */
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final DataStore dataStore;
    private final TaskService taskService;

    public TaskController(DataStore dataStore, TaskService taskService) {
        this.dataStore = dataStore;
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<TasksResponse> getTasks(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String userId) {
        List<Task> tasks = dataStore.getTasks(status, userId);
        TasksResponse response = new TasksResponse(tasks, tasks.size());
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new task
     * @param request Task creation request with validation
     * @return Created task with 201 status
     */
    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody CreateTaskRequest request) {
        Task task = taskService.createTask(request);
        return ResponseEntity.status(201).body(task);
    }

    /**
     * Update an existing task (partial update)
     * @param id Task ID to update
     * @param request Update request containing fields to modify
     * @return Updated task with 200 status
     */
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable int id,
            @RequestBody UpdateTaskRequest request) {
        Task task = taskService.updateTask(id, request);
        return ResponseEntity.ok(task);
    }
}
