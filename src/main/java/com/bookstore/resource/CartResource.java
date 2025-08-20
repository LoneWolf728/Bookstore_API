package com.bookstore.resource;

import com.bookstore.exception.*;
import com.bookstore.model.*;
import com.bookstore.util.DataStore;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Collections;

/**
 * REST resource for managing shopping cart operations.
 * Handles adding, updating, retrieving, and removing items from a customer's cart.
 */
@Path("/customers/{customerId}/cart")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CartResource {
    private static final Logger logger = LoggerFactory.getLogger(CartResource.class);

    /**
     * Adds a book item to the customer's cart.
     * Validates stock availability before adding.
     */
    @POST
    @Path("/items")
    public Response addItem(@PathParam("customerId") Integer customerId, AddCartItemRequest request) {
        logger.info("Adding item to cart for customer ID: {}", customerId);
        if (request.getBookId() == null || request.getQuantity() <= 0) {
            throw new InvalidInputException("Book ID and positive quantity are required.");
        }

        if (DataStore.getCustomer(customerId) == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " not found.");
        }
        Book book = DataStore.getBook(request.getBookId());
        if (book == null) {
            throw new BookNotFoundException("Book with ID " + request.getBookId() + " not found.");
        }

        // Check stock availability
        int currentQuantityInCart = 0;
        Cart existingCart = DataStore.getCart(customerId);
        if (existingCart != null) {
            for (CartItem item : existingCart.getItems()) {
                if (item.getBookId().equals(request.getBookId())) {
                    currentQuantityInCart = item.getQuantity();
                    break;
                }
            }
        }
        int newTotalQuantity = currentQuantityInCart + request.getQuantity();
        if (book.getStock() < newTotalQuantity) {
            throw new OutOfStockException("Book with ID " + request.getBookId() + " has insufficient stock.");
        }

        Cart cart = DataStore.getCart(customerId);
        if (cart == null) {
            cart = new Cart();
            DataStore.setCart(customerId, cart);
        }
        cart.addItem(request.getBookId(), request.getQuantity());
        logger.info("Item added to cart for customer ID: {}", customerId);
        return Response.status(Response.Status.CREATED).build();
    }

    /**
     * Retrieves the contents of a customer's cart.
     * Returns an empty list if the cart doesn't exist.
     */
    @GET
    public Response getCart(@PathParam("customerId") Integer customerId) {
        logger.info("Retrieving cart for customer ID: {}", customerId);
        if (DataStore.getCustomer(customerId) == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " not found.");
        }
        Cart cart = DataStore.getCart(customerId);
        return Response.ok(cart != null ? cart.getItems() : Collections.emptyList()).build();
    }

    /**
     * Updates the quantity of a specific book in the cart.
     * Validates stock availability before updating.
     */
    @PUT
    @Path("/items/{bookId}")
    public Response updateItemQuantity(@PathParam("customerId") Integer customerId,
                                       @PathParam("bookId") Integer bookId,
                                       UpdateCartItemRequest request) {
        logger.info("Updating item quantity in cart for customer ID: {}, book ID: {}", customerId, bookId);
        if (request.getQuantity() <= 0) {
            throw new InvalidInputException("Quantity must be positive.");
        }

        if (DataStore.getCustomer(customerId) == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " not found.");
        }
        Cart cart = DataStore.getCart(customerId);
        if (cart == null) {
            throw new CartNotFoundException("Cart for customer with ID " + customerId + " not found.");
        }

        // Check stock availability
        Book book = DataStore.getBook(bookId);
        if (book == null) {
            throw new BookNotFoundException("Book with ID " + bookId + " not found.");
        }
        if (book.getStock() < request.getQuantity()) {
            throw new OutOfStockException("Book with ID " + bookId + " has insufficient stock.");
        }

        cart.updateItemQuantity(bookId, request.getQuantity());
        logger.info("Item quantity updated in cart for customer ID: {}", customerId);
        return Response.ok().build();
    }

    /**
     * Removes a book item from the customer's cart.
     */
    @DELETE
    @Path("/items/{bookId}")
    public Response removeItem(@PathParam("customerId") Integer customerId,
                               @PathParam("bookId") Integer bookId) {
        logger.info("Removing item from cart for customer ID: {}, book ID: {}", customerId, bookId);
        if (DataStore.getCustomer(customerId) == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " not found.");
        }
        Cart cart = DataStore.getCart(customerId);
        if (cart == null) {
            throw new CartNotFoundException("Cart for customer with ID " + customerId + " not found.");
        }

        cart.removeItem(bookId);
        logger.info("Item removed from cart for customer ID: {}", customerId);
        return Response.noContent().build();
    }
}