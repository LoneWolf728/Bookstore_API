package com.bookstore.exception;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

/**
 * JAX-RS exception mapper that converts OutOfStockException to an appropriate HTTP response.
 * Maps the exception to a 400 BAD_REQUEST response with a JSON error payload.
 */
@Provider
public class OutOfStockExceptionMapper implements ExceptionMapper<OutOfStockException> {
    /**
     * Transforms the OutOfStockException into a structured error response.
     *
     * @param exception The caught OutOfStockException
     * @return A Response object with 400 status code and JSON error details
     */
    @Override
    public Response toResponse(OutOfStockException exception) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Out of Stock");
        error.put("message", exception.getMessage());
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}