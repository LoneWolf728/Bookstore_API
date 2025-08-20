package com.bookstore.exception;

/**
 * Exception thrown when a product is requested but is out of stock.
 * Used to signal inventory availability issues during order processing.
 */
public class OutOfStockException extends RuntimeException {
    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message explaining which item is out of stock
     */
    public OutOfStockException(String message) {
        super(message);
    }
}