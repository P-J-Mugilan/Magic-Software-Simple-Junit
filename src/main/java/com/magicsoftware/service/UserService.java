package com.magicsoftware.service;


import com.magicsoftware.exception.InvalidUserException;
import com.magicsoftware.model.User;

/**
 * Service class that contains business logic

 * This is where we write rules like
 * - Username should not be empty
 * - Email must be valid
 * - Age must be >= 18
 */
public class UserService {

    /**
     * Method to register user

     * @param user User object
     * @return success message if valid
     */
    public String registerUser(User user) {

        // Check username
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new InvalidUserException("Username cannot be empty");
        }

        // Check email format
        if (!user.getEmail().contains("@")) {
            throw new InvalidUserException("Invalid email format");
        }

        // Check age condition
        if (user.getAge() < 18) {
            throw new InvalidUserException("User must be at least 18 years old");
        }

        // If all validations pass
        return "User registered successfully";
    }
}
