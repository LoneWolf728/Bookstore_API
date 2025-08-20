package com.bookstore.exception;

/**
 * Exception thrown when an author is requested but cannot be found in the system.
 * This is typically used in REST endpoints when client requests reference a non-existent author ID.
 */
public class AuthorNotFoundException extends RuntimeException {
    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message explaining the error condition
     */
    public AuthorNotFoundException(String message) {
        super(message);
    }
}