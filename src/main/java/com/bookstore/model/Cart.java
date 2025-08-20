package com.bookstore.model;

import com.bookstore.exception.CartItemNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a shopping cart that contains multiple cart items.
 * Manages the collection of items that a customer intends to purchase.
 */
public class Cart {
    private List<CartItem> items;  // Collection of items in the cart

    /**
     * Creates a new empty cart.
     */
    public Cart() {
        this.items = new ArrayList<>();
    }

    /**
     * Adds a book to the cart or increases its quantity if already present.
     *
     * @param bookId The ID of the book to add
     * @param quantity The number of copies to add
     * @throws IllegalArgumentException if quantity is not positive
     */
    public void addItem(Integer bookId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        for (CartItem item : items) {
            if (item.getBookId().equals(bookId)) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        CartItem newItem = new CartItem();
        newItem.setBookId(bookId);
        newItem.setQuantity(quantity);
        items.add(newItem);
    }

    /**
     * Updates the quantity of an existing cart item.
     *
     * @param bookId The ID of the book to update
     * @param quantity The new quantity to set
     * @throws IllegalArgumentException if quantity is not positive
     * @throws CartItemNotFoundException if the book is not in the cart
     */
    public void updateItemQuantity(Integer bookId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        for (CartItem item : items) {
            if (item.getBookId().equals(bookId)) {
                item.setQuantity(quantity);
                return;
            }
        }
        throw new CartItemNotFoundException("Cart item with bookId " + bookId + " not found");
    }

    /**
     * Removes an item completely from the cart.
     *
     * @param bookId The ID of the book to remove
     * @throws CartItemNotFoundException if the book is not in the cart
     */
    public void removeItem(Integer bookId) {
        boolean removed = items.removeIf(item -> item.getBookId().equals(bookId));
        if (!removed) {
            throw new CartItemNotFoundException("Cart item with bookId " + bookId + " not found");
        }
    }

    /**
     * @return A defensive copy of the items in the cart
     */
    public List<CartItem> getItems() {
        return new ArrayList<>(items);
    }
}