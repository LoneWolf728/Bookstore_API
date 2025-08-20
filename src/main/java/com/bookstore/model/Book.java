package com.bookstore.model;

/**
 * Entity class that represents a book in the bookstore inventory system.
 * Contains details about the book including identification, publication information, and inventory status.
 */
public class Book {
    private Integer id;          // Unique identifier for the book
    private String title;        // Title of the book
    private Integer authorId;    // Foreign key reference to the author
    private String isbn;         // International Standard Book Number - unique book identifier
    private int publicationYear; // Year when the book was published
    private double price;        // Retail price of the book
    private int stock;           // Current quantity available in inventory

    /**
     * Default no-argument constructor required for JSON/ORM deserialization.
     */
    public Book() {}

    /**
     * Constructs a complete book with all attributes specified.
     *
     * @param id Unique identifier for the book
     * @param title The book's title
     * @param authorId The ID of the author who wrote the book
     * @param isbn The book's ISBN
     * @param publicationYear Year the book was published
     * @param price The book's retail price
     * @param stock Number of copies in inventory
     */
    public Book(Integer id, String title, Integer authorId, String isbn,
                int publicationYear, double price, int stock) {
        this.id = id;
        this.title = title;
        this.authorId = authorId;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.price = price;
        this.stock = stock;
    }

    // Standard getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getAuthorId() { return authorId; }
    public void setAuthorId(Integer authorId) { this.authorId = authorId; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}