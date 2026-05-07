package com.developer.test.controller;

import com.developer.test.dto.UsersResponse;
import com.developer.test.dto.request.CreateUserRequest;
import com.developer.test.exception.ResourceNotFoundException;
import com.developer.test.model.User;
import com.developer.test.service.DataStore;
import com.developer.test.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

/**
 * REST controller for user management
 * All exceptions are handled by GlobalExceptionHandler
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final DataStore dataStore;
    private final UserService userService;

    public UserController(DataStore dataStore, UserService userService) {
        this.dataStore = dataStore;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<UsersResponse> getUsers() {
        List<User> users = dataStore.getUsers();
        UsersResponse response = new UsersResponse(users, users.size());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        User user = dataStore.getUserById(id);
        if (user == null) {
            throw new ResourceNotFoundException("User", id);
        }
        return ResponseEntity.ok(user);
    }

    /**
     * Create a new user
     * @param request User creation request with validation
     * @return Created user with 201 status
     */
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody CreateUserRequest request) {
        User user = userService.createUser(request);
        return ResponseEntity.status(201).body(user);
    }
}
