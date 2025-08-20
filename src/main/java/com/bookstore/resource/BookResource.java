package com.bookstore.resource;

import com.bookstore.exception.*;
import com.bookstore.model.Book;
import com.bookstore.util.DataStore;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Calendar;
import java.util.List;

/**
 * REST resource for managing book-related operations.
 * Provides CRUD endpoints for books in the bookstore system.
 */
@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookResource {
    private static final Logger logger = LoggerFactory.getLogger(BookResource.class);

    /**
     * Creates a new book in the system.
     * Validates required fields, price constraints, and author existence.
     */
    @POST
    public Response createBook(Book book) {
        logger.info("Creating book: {}", book.getTitle());
        if (book.getTitle() == null || book.getTitle().isEmpty() ||
                book.getAuthorId() == null ||
                book.getIsbn() == null || book.getIsbn().isEmpty() ||
                book.getPrice() <= 0 ||
                book.getStock() < 0) {
            throw new InvalidInputException("All fields are required, price must be positive, stock cannot be negative.");
        }

        if (DataStore.getAuthor(book.getAuthorId()) == null) {
            throw new AuthorNotFoundException("Author with ID " + book.getAuthorId() + " not found.");
        }

        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        if (book.getPublicationYear() > currentYear) {
            throw new InvalidInputException("Publication year cannot be in the future.");
        }

        Integer id = DataStore.getNextBookId();
        book.setId(id);
        DataStore.addBook(book);
        logger.info("Book created with ID: {}", id);
        return Response.status(Response.Status.CREATED).entity(book).build();
    }

    /**
     * Retrieves all books from the data store.
     */
    @GET
    public Response getAllBooks() {
        logger.info("Retrieving all books");
        List<Book> allBooks = DataStore.getAllBooks();
        return Response.ok(allBooks).build();
    }

    /**
     * Retrieves a specific book by ID.
     *
     * @param id The unique identifier of the book
     */
    @GET
    @Path("/{id}")
    public Response getBook(@PathParam("id") Integer id) {
        logger.info("Retrieving book with ID: {}", id);
        Book book = DataStore.getBook(id);
        if (book == null) {
            throw new BookNotFoundException("Book with ID " + id + " not found.");
        }
        return Response.ok(book).build();
    }

    /**
     * Updates an existing book's information.
     * Only updates fields that are provided and validates their constraints.
     */
    @PUT
    @Path("/{id}")
    public Response updateBook(@PathParam("id") Integer id, Book updatedBook) {
        logger.info("Updating book with ID: {}", id);
        Book existingBook = DataStore.getBook(id);
        if (existingBook == null) {
            throw new BookNotFoundException("Book with ID " + id + " not found.");
        }

        if (updatedBook.getTitle() != null && !updatedBook.getTitle().isEmpty()) {
            existingBook.setTitle(updatedBook.getTitle());
        }
        if (updatedBook.getAuthorId() != null) {
            if (DataStore.getAuthor(updatedBook.getAuthorId()) == null) {
                throw new AuthorNotFoundException("Author with ID " + updatedBook.getAuthorId() + " not found.");
            }
            existingBook.setAuthorId(updatedBook.getAuthorId());
        }
        if (updatedBook.getIsbn() != null && !updatedBook.getIsbn().isEmpty()) {
            existingBook.setIsbn(updatedBook.getIsbn());
        }
        if (updatedBook.getPublicationYear() != 0) {
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            if (updatedBook.getPublicationYear() > currentYear) {
                throw new InvalidInputException("Publication year cannot be in the future.");
            }
            existingBook.setPublicationYear(updatedBook.getPublicationYear());
        }
        if (updatedBook.getPrice() > 0) {
            existingBook.setPrice(updatedBook.getPrice());
        }
        if (updatedBook.getStock() >= 0) {
            existingBook.setStock(updatedBook.getStock());
        }

        DataStore.updateBook(existingBook);
        logger.info("Book updated with ID: {}", id);
        return Response.ok(existingBook).build();
    }

    /**
     * Removes a book from the system.
     */
    @DELETE
    @Path("/{id}")
    public Response deleteBook(@PathParam("id") Integer id) {
        logger.info("Deleting book with ID: {}", id);
        Book book = DataStore.getBook(id);
        if (book == null) {
            throw new BookNotFoundException("Book with ID " + id + " not found.");
        }
        DataStore.deleteBook(id);
        logger.info("Book deleted with ID: {}", id);
        return Response.noContent().build();
    }
}