package com.bookstore.model;

/**
 * Data transfer object used for adding an item to the shopping cart.
 * Contains the book identifier and quantity to be added.
 */
public class AddCartItemRequest {
    private Integer bookId;  // The ID of the book to add to the cart
    private int quantity;    // The number of copies to add

    /**
     * Default no-argument constructor required for JSON deserialization.
     */
    public AddCartItemRequest() {}

    /**
     * @return The ID of the book to add to the cart
     */
    public Integer getBookId() { return bookId; }

    /**
     * @param bookId The ID of the book to add
     */
    public void setBookId(Integer bookId) { this.bookId = bookId; }

    /**
     * @return The quantity of books to add
     */
    public int getQuantity() { return quantity; }

    /**
     * @param quantity The quantity of books to add
     */
    public void setQuantity(int quantity) { this.quantity = quantity; }
}