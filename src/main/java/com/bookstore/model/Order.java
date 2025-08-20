package com.bookstore.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an order placed by a customer in the bookstore system.
 * Contains order identification and the collection of ordered items.
 */
public class Order {
    private Integer id;          // Unique identifier for the order
    private Integer customerId;  // Reference to the customer who placed the order
    private List<OrderItem> items; // Collection of items in this order

    /**
     * Creates a new empty order with no items.
     */
    public Order() {
        this.items = new ArrayList<>();
    }

    // Standard getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    /**
     * @return A defensive copy of the items in this order
     */
    public List<OrderItem> getItems() { return new ArrayList<>(items); }

    /**
     * @param items The list of order items to set (creates a defensive copy)
     */
    public void setItems(List<OrderItem> items) { this.items = new ArrayList<>(items); }
}