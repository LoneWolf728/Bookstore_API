package com.bookstore.model;

/**
 * Entity class that represents a customer in the bookstore system.
 * Contains personal information and the customer's shopping cart.
 */
public class Customer {
    private Integer id;       // Unique identifier for the customer
    private String firstName; // Customer's first name
    private String lastName;  // Customer's last name
    private String email;     // Customer's email address (used for authentication/communication)
    private String password;  // Customer's hashed password
    private Cart cart;        // The customer's current shopping cart

    /**
     * Default no-argument constructor required for JSON/ORM deserialization.
     */
    public Customer() {}

    /**
     * Constructs a customer with all personal details but no cart.
     *
     * @param id The unique identifier for the customer
     * @param firstName The customer's first name
     * @param lastName The customer's last name
     * @param email The customer's email address
     * @param password The customer's password
     */
    public Customer(Integer id, String firstName, String lastName, String email, String password) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    // Standard getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Cart getCart() { return cart; }
    public void setCart(Cart cart) { this.cart = cart; }
}