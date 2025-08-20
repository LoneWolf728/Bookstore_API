package com.bookstore.resource;

import com.bookstore.exception.*;
import com.bookstore.model.*;
import com.bookstore.util.DataStore;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * REST resource for managing customer-related operations.
 * Provides CRUD endpoints and related functionality for customers.
 */
@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerResource {
    private static final Logger logger = LoggerFactory.getLogger(CustomerResource.class);

    /**
     * Creates a new customer in the system.
     * Validates that required fields are present and email is unique.
     * A new cart is automatically created for each new customer.
     */
    @POST
    public Response createCustomer(Customer customer) {
        logger.info("Creating customer: {} {}", customer.getFirstName(), customer.getLastName());
        if (customer.getFirstName() == null || customer.getFirstName().isEmpty() ||
                customer.getLastName() == null || customer.getLastName().isEmpty() ||
                customer.getEmail() == null || customer.getEmail().isEmpty() ||
                customer.getPassword() == null || customer.getPassword().isEmpty()) {
            throw new InvalidInputException("First name, last name, email, and password are required.");
        }

        // Check for email uniqueness
        for (Customer existing : DataStore.getAllCustomers()) {
            if (existing.getEmail().equals(customer.getEmail())) {
                throw new InvalidInputException("Email '" + customer.getEmail() + "' is already in use.");
            }
        }

        Integer id = DataStore.getNextCustomerId();
        customer.setId(id);
        Cart cart = new Cart();
        DataStore.setCart(id, cart);
        customer.setCart(cart);
        DataStore.addCustomer(customer);
        logger.info("Customer created with ID: {}", id);
        return Response.status(Response.Status.CREATED).entity(customer).build();
    }

    /**
     * Retrieves all customers from the data store.
     * Populates each customer with their associated cart.
     */
    @GET
    public Response getAllCustomers() {
        logger.info("Retrieving all customers");
        List<Customer> allCustomers = DataStore.getAllCustomers();
        for (Customer customer : allCustomers) {
            customer.setCart(DataStore.getCart(customer.getId()));
        }
        return Response.ok(allCustomers).build();
    }

    /**
     * Retrieves a specific customer by ID.
     * Includes the customer's cart in the response.
     *
     * @param id The unique identifier of the customer
     */
    @GET
    @Path("/{id}")
    public Response getCustomer(@PathParam("id") Integer id) {
        logger.info("Retrieving customer with ID: {}", id);
        Customer customer = DataStore.getCustomer(id);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer with ID " + id + " not found.");
        }
        customer.setCart(DataStore.getCart(id));
        return Response.ok(customer).build();
    }

    /**
     * Updates an existing customer's information.
     * Only updates fields that are provided in the request.
     * Validates email uniqueness when email is being updated.
     */
    @PUT
    @Path("/{id}")
    public Response updateCustomer(@PathParam("id") Integer id, Customer updatedCustomer) {
        logger.info("Updating customer with ID: {}", id);
        Customer existingCustomer = DataStore.getCustomer(id);
        if (existingCustomer == null) {
            throw new CustomerNotFoundException("Customer with ID " + id + " not found.");
        }

        if (updatedCustomer.getFirstName() != null && !updatedCustomer.getFirstName().isEmpty()) {
            existingCustomer.setFirstName(updatedCustomer.getFirstName());
        }
        if (updatedCustomer.getLastName() != null && !updatedCustomer.getLastName().isEmpty()) {
            existingCustomer.setLastName(updatedCustomer.getLastName());
        }
        if (updatedCustomer.getEmail() != null && !updatedCustomer.getEmail().isEmpty()) {
            // Check email uniqueness among other customers
            for (Customer c : DataStore.getAllCustomers()) {
                if (c.getId().equals(id)) continue;
                if (c.getEmail().equals(updatedCustomer.getEmail())) {
                    throw new InvalidInputException("Email '" + updatedCustomer.getEmail() + "' is already in use.");
                }
            }
            existingCustomer.setEmail(updatedCustomer.getEmail());
        }
        if (updatedCustomer.getPassword() != null && !updatedCustomer.getPassword().isEmpty()) {
            existingCustomer.setPassword(updatedCustomer.getPassword());
        }

        DataStore.updateCustomer(existingCustomer);
        existingCustomer.setCart(DataStore.getCart(id));
        logger.info("Customer updated with ID: {}", id);
        return Response.ok(existingCustomer).build();
    }

    /**
     * Removes a customer from the system.
     * Also removes the customer's associated cart.
     */
    @DELETE
    @Path("/{id}")
    public Response deleteCustomer(@PathParam("id") Integer id) {
        logger.info("Deleting customer with ID: {}", id);
        Customer customer = DataStore.getCustomer(id);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer with ID " + id + " not found.");
        }
        DataStore.deleteCustomer(id);
        DataStore.setCart(id, null);
        logger.info("Customer deleted with ID: {}", id);
        return Response.noContent().build();
    }
}