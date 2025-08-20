package com.bookstore.exception;

/**
 * Exception thrown when a cart item is requested but cannot be found in the system.
 * Used in REST endpoints when client requests reference a non-existent cart item.
 */
public class CartItemNotFoundException extends RuntimeException {
    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message explaining the error condition
     */
    public CartItemNotFoundException(String message) {
        super(message);
    }
}