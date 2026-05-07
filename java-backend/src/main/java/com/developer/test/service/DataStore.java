package com.developer.test.service;

import com.developer.test.enums.TaskStatus;
import com.developer.test.enums.UserRole;
import com.developer.test.model.Task;
import com.developer.test.model.User;
import com.developer.test.dto.StatsResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class DataStore {
    private final ConcurrentHashMap<Integer, User> users = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Integer, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicInteger nextUserId = new AtomicInteger(1);
    private final AtomicInteger nextTaskId = new AtomicInteger(1);

    public DataStore() {
        // Initialize with sample data using enums for type safety
        users.put(1, new User(1, "John Doe", "john@example.com", UserRole.DEVELOPER));
        users.put(2, new User(2, "Jane Smith", "jane@example.com", UserRole.DESIGNER));
        users.put(3, new User(3, "Bob Johnson", "bob@example.com", UserRole.MANAGER));

        tasks.put(1, new Task(1, "Implement authentication", TaskStatus.PENDING, 1));
        tasks.put(2, new Task(2, "Design user interface", TaskStatus.IN_PROGRESS, 2));
        tasks.put(3, new Task(3, "Review code changes", TaskStatus.COMPLETED, 3));

        nextUserId.set(4);
        nextTaskId.set(4);
    }

    public List<User> getUsers() {
        return new ArrayList<>(users.values());
    }

    public User getUserById(int id) {
        return users.get(id);
    }

    public List<Task> getTasks(String status, String userId) {
        List<Task> allTasks = new ArrayList<>(tasks.values());

        return allTasks.stream()
                .filter(task -> {
                    // Match status: compare enum value with string parameter
                    boolean matchStatus = status == null || status.isEmpty() ||
                            task.getStatus().getValue().equals(status.toLowerCase());
                    boolean matchUserId = userId == null || userId.isEmpty() ||
                            task.getUserId() == parseUserId(userId);
                    return matchStatus && matchUserId;
                })
                .collect(Collectors.toList());
    }

    /**
     * Safely parse userId string to integer
     * Returns -1 if parsing fails (won't match any valid user ID)
     */
    private int parseUserId(String userId) {
        try {
            return Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            return -1; // Invalid userId won't match any task
        }
    }

    public StatsResponse getStats() {
        StatsResponse stats = new StatsResponse();
        stats.getUsers().setTotal(users.size());
        stats.getTasks().setTotal(tasks.size());

        for (Task task : tasks.values()) {
            // Using enum constants - type-safe and compile-time checked
            TaskStatus status = task.getStatus();
            if (status == null) continue; // Skip tasks with null status

            switch (status) {
                case PENDING:
                    stats.getTasks().setPending(stats.getTasks().getPending() + 1);
                    break;
                case IN_PROGRESS:
                    stats.getTasks().setInProgress(stats.getTasks().getInProgress() + 1);
                    break;
                case COMPLETED:
                    stats.getTasks().setCompleted(stats.getTasks().getCompleted() + 1);
                    break;
            }
        }

        return stats;
    }

    // Data access methods for User operations
    public void saveUser(User user) {
        users.put(user.getId(), user);
    }

    public boolean userExists(int userId) {
        return users.containsKey(userId);
    }

    public boolean emailExists(String email) {
        return users.values().stream()
                .anyMatch(user -> user.getEmail().equalsIgnoreCase(email.trim()));
    }

    public int getNextUserId() {
        return nextUserId.getAndIncrement();
    }

    // Data access methods for Task operations
    public void saveTask(Task task) {
        tasks.put(task.getId(), task);
    }

    public Task getTaskById(int id) {
        return tasks.get(id);
    }

    public int getNextTaskId() {
        return nextTaskId.getAndIncrement();
    }
}
