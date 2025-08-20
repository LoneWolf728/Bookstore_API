package com.bookstore.resource;

import com.bookstore.exception.*;
import com.bookstore.model.*;
import com.bookstore.util.DataStore;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

/**
 * REST resource for managing customer order operations.
 * Provides endpoints to create and retrieve orders for customers.
 */
@Path("/customers/{customerId}/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {
    private static final Logger logger = LoggerFactory.getLogger(OrderResource.class);

    /**
     * Creates a new order from the customer's current cart contents.
     * Validates stock availability, updates inventory, and clears the cart after order creation.
     */
    @POST
    public Response createOrder(@PathParam("customerId") Integer customerId) {
        logger.info("Creating order for customer ID: {}", customerId);
        Customer customer = DataStore.getCustomer(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " not found.");
        }

        Cart cart = DataStore.getCart(customerId);
        if (cart == null || cart.getItems().isEmpty()) {
            throw new InvalidInputException("Cart is empty or does not exist.");
        }

        // Verify that all books exist and have sufficient stock
        for (CartItem item : cart.getItems()) {
            Book book = DataStore.getBook(item.getBookId());
            if (book == null) {
                throw new BookNotFoundException("Book with ID " + item.getBookId() + " not found.");
            }
            if (book.getStock() < item.getQuantity()) {
                throw new OutOfStockException("Book with ID " + item.getBookId() + " has insufficient stock.");
            }
        }

        // Create order and transfer items from cart
        Order order = new Order();
        order.setId(DataStore.getNextOrderId());
        order.setCustomerId(customerId);
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem item : cart.getItems()) {
            Book book = DataStore.getBook(item.getBookId());
            OrderItem orderItem = new OrderItem();
            orderItem.setBookId(item.getBookId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(book.getPrice());
            orderItems.add(orderItem);
            // Reduce inventory stock
            book.setStock(book.getStock() - item.getQuantity());
            DataStore.updateBook(book);
        }
        order.setItems(orderItems);

        DataStore.addOrder(customerId, order);
        DataStore.setCart(customerId, null);  // Clear the cart
        logger.info("Order created with ID: {} for customer ID: {}", order.getId(), customerId);
        return Response.status(Response.Status.CREATED).entity(order).build();
    }

    /**
     * Retrieves all orders for a specific customer.
     */
    @GET
    public Response getOrders(@PathParam("customerId") Integer customerId) {
        logger.info("Retrieving orders for customer ID: {}", customerId);
        if (DataStore.getCustomer(customerId) == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " not found.");
        }
        List<Order> customerOrders = DataStore.getOrders(customerId);
        return Response.ok(customerOrders).build();
    }

    /**
     * Retrieves a specific order by ID for a customer.
     */
    @GET
    @Path("/{orderId}")
    public Response getOrder(@PathParam("customerId") Integer customerId,
                             @PathParam("orderId") Integer orderId) {
        logger.info("Retrieving order ID: {} for customer ID: {}", orderId, customerId);
        if (DataStore.getCustomer(customerId) == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " not found.");
        }
        Order order = DataStore.getOrder(customerId, orderId);
        if (order == null) {
            throw new OrderNotFoundException("Order with ID " + orderId + " not found for customer " + customerId + ".");
        }
        return Response.ok(order).build();
    }
}