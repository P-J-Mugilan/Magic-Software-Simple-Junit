package com.magicsoftware.service;



import com.magicsoftware.exception.InvalidUserException;
import com.magicsoftware.model.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for UserService

 * Each method tests one scenario
 * Naming convention test + what we are testing
 */
public class UserServiceTest {

    UserService userService = new UserService();

    // Test case: Valid user should register successfully
    @Test
    void testValidUser() {
        User user = new User("Mugilan", "mugilan@gmail.com", 22);

        String result = userService.registerUser(user);

        assertEquals("User registered successfully", result);
    }

    // Test case: Username is empty

    @Test
    void testEmptyUsername() {
        User user = new User("", "test@gmail.com", 22);

        Exception exception = assertThrows(
                InvalidUserException.class,
                () -> userService.registerUser(user)
        );

        assertEquals("Username cannot be empty", exception.getMessage());
    }

    // Test case: Invalid email format

    @Test
    void testInvalidEmail() {
        User user = new User("John", "invalid-email", 22);

        Exception exception = assertThrows(
                InvalidUserException.class,
                () -> userService.registerUser(user)
        );

        assertEquals("Invalid email format", exception.getMessage());
    }

    // Test case: Age less than 18

    @Test
    void testUnderAge() {
        User user = new User("John", "john@gmail.com", 16);

        Exception exception = assertThrows(
                InvalidUserException.class,
                () -> userService.registerUser(user)
        );

        assertEquals("User must be at least 18 years old", exception.getMessage());
    }
}