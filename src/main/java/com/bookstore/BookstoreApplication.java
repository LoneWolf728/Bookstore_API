package com.bookstore;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

/**
 * Main JAX-RS application class for the bookstore API.
 * Configures the base API path and enables auto-discovery of resources and providers.
 */
@ApplicationPath("/api")
public class BookstoreApplication extends Application {
    // JAX-RS application class with base path /api
}