package com.developer.test.service;

import com.developer.test.dto.request.CreateUserRequest;
import com.developer.test.enums.UserRole;
import com.developer.test.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final DataStore dataStore;

    public UserService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    /**
     * Creates a new user with validation
     *
     * @param request Request DTO containing user details
     * @return Created user with generated ID
     * @throws com.developer.test.exception.ValidationException if email already exists
     */
    public User createUser(CreateUserRequest request) {
        // Check for duplicate email
        if (dataStore.emailExists(request.getEmail())) {
            throw new com.developer.test.exception.ValidationException(
                "Email '" + request.getEmail() + "' is already in use"
            );
        }

        // Validate and parse role using enum (throws IllegalArgumentException if invalid)
        UserRole userRole = UserRole.fromString(request.getRole());

        // Generate unique ID
        int id = dataStore.getNextUserId();

        // Create user object with enum
        User user = new User(id, request.getName().trim(), request.getEmail().trim(), userRole);

        // Save to data store
        dataStore.saveUser(user);

        return user;
    }
}

