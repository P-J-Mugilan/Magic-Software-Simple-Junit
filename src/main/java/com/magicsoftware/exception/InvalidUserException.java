package com.magicsoftware.exception;


/**
 * Custom exception class

 * Why do we create this
 * Instead of using generic exceptions, we create our own
 * to clearly indicate user validation errors
 */
public class InvalidUserException extends RuntimeException {

    public InvalidUserException(String message) {
        super(message);
    }
}
