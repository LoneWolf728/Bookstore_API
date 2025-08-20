package com.bookstore.model;

/**
 * Data transfer object that encapsulates a request to update an item's quantity in the shopping cart.
 * Used for API endpoints that handle cart item modifications.
 */
public class UpdateCartItemRequest {
    private int quantity;  // The new quantity to set for the cart item

    /**
     * Default no-argument constructor required for JSON deserialization.
     */
    public UpdateCartItemRequest() {}

    /**
     * @return The requested quantity for the cart item
     */
    public int getQuantity() { return quantity; }

    /**
     * @param quantity The quantity to set for the cart item
     */
    public void setQuantity(int quantity) { this.quantity = quantity; }
}