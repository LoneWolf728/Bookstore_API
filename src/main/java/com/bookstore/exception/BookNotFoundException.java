package com.bookstore.exception;

/**
 * Exception thrown when a book is requested but cannot be found in the system.
 * Used in REST endpoints when client requests reference a non-existent book ID.
 */
public class BookNotFoundException extends RuntimeException {
    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message explaining the error condition
     */
    public BookNotFoundException(String message) {
        super(message);
    }
}