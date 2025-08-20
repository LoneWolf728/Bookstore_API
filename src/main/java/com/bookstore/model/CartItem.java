package com.bookstore.model;

/**
 * Represents an individual book item in a shopping cart.
 * Contains reference to a book and its requested quantity.
 */
public class CartItem {
    private Integer bookId;  // Reference to the book being added to cart
    private int quantity;    // Number of copies of this book in the cart

    /**
     * Default no-argument constructor required for JSON deserialization.
     */
    public CartItem() {}

    /**
     * @return The ID of the book in this cart item
     */
    public Integer getBookId() { return bookId; }

    /**
     * @param bookId The ID of the book to set for this cart item
     */
    public void setBookId(Integer bookId) { this.bookId = bookId; }

    /**
     * @return The quantity of this book in the cart
     */
    public int getQuantity() { return quantity; }

    /**
     * @param quantity The quantity to set for this cart item
     */
    public void setQuantity(int quantity) { this.quantity = quantity; }
}