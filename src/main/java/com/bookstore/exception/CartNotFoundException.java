package com.bookstore.exception;

/**
 * Exception thrown when a shopping cart is requested but cannot be found in the system.
 * Used in REST endpoints when client requests reference a non-existent cart.
 */
public class CartNotFoundException extends RuntimeException {
    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message explaining the error condition
     */
    public CartNotFoundException(String message) {
        super(message);
    }
}