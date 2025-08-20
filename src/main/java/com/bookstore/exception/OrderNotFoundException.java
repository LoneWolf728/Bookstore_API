package com.bookstore.exception;

/**
 * Exception thrown when an order is requested but cannot be found in the system.
 * Used in REST endpoints when client requests reference a non-existent order.
 */
public class OrderNotFoundException extends RuntimeException {
    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message explaining the error condition
     */
    public OrderNotFoundException(String message) {
        super(message);
    }
}