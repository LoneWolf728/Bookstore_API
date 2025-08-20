package com.bookstore.exception;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

/**
 * JAX-RS exception mapper that converts CartItemNotFoundException to an appropriate HTTP response.
 * Maps the exception to a 404 NOT_FOUND response with a JSON error payload.
 */
@Provider
public class CartItemNotFoundExceptionMapper implements ExceptionMapper<CartItemNotFoundException> {
    /**
     * Transforms the CartItemNotFoundException into a structured error response.
     *
     * @param exception The caught CartItemNotFoundException
     * @return A Response object with 404 status code and JSON error details
     */
    @Override
    public Response toResponse(CartItemNotFoundException exception) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Cart Item Not Found");
        error.put("message", exception.getMessage());
        return Response.status(Response.Status.NOT_FOUND)
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}