package com.bookstore.exception;

/**
 * Exception thrown when a customer is requested but cannot be found in the system.
 * Used in REST endpoints when client requests reference a non-existent customer.
 */
public class CustomerNotFoundException extends RuntimeException {
    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message explaining the error condition
     */
    public CustomerNotFoundException(String message) {
        super(message);
    }
}