package com.bookstore.model;

/**
 * Represents an individual book item within an order.
 * Contains the book reference, quantity ordered, and the price at the time of purchase.
 */
public class OrderItem {
    private Integer bookId;  // Reference to the book that was ordered
    private int quantity;    // Number of copies purchased in this order
    private double price;    // Price per unit at the time of purchase (captures historical pricing)

    /**
     * Default no-argument constructor required for JSON/ORM deserialization.
     */
    public OrderItem() {}

    /**
     * @return The ID of the book in this order item
     */
    public Integer getBookId() { return bookId; }

    /**
     * @param bookId The ID of the book to set for this order item
     */
    public void setBookId(Integer bookId) { this.bookId = bookId; }

    /**
     * @return The quantity of this book in the order
     */
    public int getQuantity() { return quantity; }

    /**
     * @param quantity The quantity to set for this order item
     */
    public void setQuantity(int quantity) { this.quantity = quantity; }

    /**
     * @return The unit price of the book at time of purchase
     */
    public double getPrice() { return price; }

    /**
     * @param price The price to set for this order item
     */
    public void setPrice(double price) { this.price = price; }
}