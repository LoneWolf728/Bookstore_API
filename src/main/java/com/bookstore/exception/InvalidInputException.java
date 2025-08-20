package com.bookstore.exception;

/**
 * Exception thrown when input validation fails in the application.
 * Used to signal that client-provided data is invalid or improperly formatted.
 */
public class InvalidInputException extends RuntimeException {
    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message explaining the validation error
     */
    public InvalidInputException(String message) {
        super(message);
    }
}