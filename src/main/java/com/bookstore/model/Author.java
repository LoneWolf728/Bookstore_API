package com.bookstore.model;

/**
 * Entity class that represents an author in the bookstore system.
 * Contains author's basic information and biographical data.
 */
public class Author {
    private Integer id;       // Unique identifier for the author
    private String name;      // Full name of the author
    private String biography; // Author's biographical information

    /**
     * Default no-argument constructor required for JSON/ORM deserialization.
     */
    public Author() {}

    /**
     * Constructs a complete author with all attributes specified.
     *
     * @param id The unique identifier for the author
     * @param name The author's full name
     * @param biography The author's biographical information
     */
    public Author(Integer id, String name, String biography) {
        this.id = id;
        this.name = name;
        this.biography = biography;
    }

    // Standard getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBiography() { return biography; }
    public void setBiography(String biography) { this.biography = biography; }
}