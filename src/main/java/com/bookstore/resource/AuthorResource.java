package com.bookstore.resource;

import com.bookstore.exception.*;
import com.bookstore.model.Author;
import com.bookstore.model.Book;
import com.bookstore.util.DataStore;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;

/**
 * REST resource for managing author-related operations.
 * Provides CRUD endpoints and related functionality for authors.
 */
@Path("/authors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthorResource {
    private static final Logger logger = LoggerFactory.getLogger(AuthorResource.class);

    /**
     * Creates a new author in the system.
     * Validates that required fields are present.
     */
    @POST
    public Response createAuthor(Author author) {
        logger.info("Creating author: {}", author.getName());
        if (author.getName() == null || author.getName().isEmpty() ||
                author.getBiography() == null || author.getBiography().isEmpty()) {
            throw new InvalidInputException("Name and biography are required.");
        }

        Integer id = DataStore.getNextAuthorId();
        author.setId(id);
        DataStore.addAuthor(author);
        logger.info("Author created with ID: {}", id);
        return Response.status(Response.Status.CREATED).entity(author).build();
    }

    /**
     * Retrieves all authors from the data store.
     */
    @GET
    public Response getAllAuthors() {
        logger.info("Retrieving all authors");
        List<Author> allAuthors = DataStore.getAllAuthors();
        return Response.ok(allAuthors).build();
    }

    /**
     * Retrieves a specific author by ID.
     * @param id The unique identifier of the author
     */
    @GET
    @Path("/{id}")
    public Response getAuthor(@PathParam("id") Integer id) {
        logger.info("Retrieving author with ID: {}", id);
        Author author = DataStore.getAuthor(id);
        if (author == null) {
            throw new AuthorNotFoundException("Author with ID " + id + " not found.");
        }
        return Response.ok(author).build();
    }

    /**
     * Updates an existing author's information.
     * Only updates fields that are provided in the request.
     */
    @PUT
    @Path("/{id}")
    public Response updateAuthor(@PathParam("id") Integer id, Author updatedAuthor) {
        logger.info("Updating author with ID: {}", id);
        Author existingAuthor = DataStore.getAuthor(id);
        if (existingAuthor == null) {
            throw new AuthorNotFoundException("Author with ID " + id + " not found.");
        }

        if (updatedAuthor.getName() != null && !updatedAuthor.getName().isEmpty()) {
            existingAuthor.setName(updatedAuthor.getName());
        }
        if (updatedAuthor.getBiography() != null && !updatedAuthor.getBiography().isEmpty()) {
            existingAuthor.setBiography(updatedAuthor.getBiography());
        }

        DataStore.updateAuthor(existingAuthor);
        logger.info("Author updated with ID: {}", id);
        return Response.ok(existingAuthor).build();
    }

    /**
     * Removes an author from the system.
     */
    @DELETE
    @Path("/{id}")
    public Response deleteAuthor(@PathParam("id") Integer id) {
        logger.info("Deleting author with ID: {}", id);
        Author author = DataStore.getAuthor(id);
        if (author == null) {
            throw new AuthorNotFoundException("Author with ID " + id + " not found.");
        }
        DataStore.deleteAuthor(id);
        logger.info("Author deleted with ID: {}", id);
        return Response.noContent().build();
    }

    /**
     * Retrieves all books written by a specific author.
     */
    @GET
    @Path("/{id}/books")
    public Response getAuthorBooks(@PathParam("id") Integer id) {
        logger.info("Retrieving books for author with ID: {}", id);
        Author author = DataStore.getAuthor(id);
        if (author == null) {
            throw new AuthorNotFoundException("Author with ID " + id + " not found.");
        }
        List<Book> authorBooks = DataStore.getAllBooks().stream()
                .filter(book -> book.getAuthorId().equals(id))
                .collect(Collectors.toList());
        return Response.ok(authorBooks).build();
    }
}