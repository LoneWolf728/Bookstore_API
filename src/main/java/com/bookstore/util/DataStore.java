package com.bookstore.util;

import com.bookstore.model.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * In-memory data storage utility for the bookstore application.
 * Maintains collections for all entity types and provides access methods.
 */
public class DataStore {
    // Collection storage for different entity types
    private static final Map<Integer, Book> books = new HashMap<>();
    private static final Map<Integer, Author> authors = new HashMap<>();
    private static final Map<Integer, Customer> customers = new HashMap<>();
    private static final Map<Integer, Cart> carts = new HashMap<>();
    private static final Map<Integer, List<Order>> orders = new HashMap<>();

    // ID generators for each entity type
    private static final AtomicInteger nextBookId = new AtomicInteger(1);
    private static final AtomicInteger nextAuthorId = new AtomicInteger(1);
    private static final AtomicInteger nextCustomerId = new AtomicInteger(1);
    private static final AtomicInteger nextOrderId = new AtomicInteger(1);

    // Book operations
    public static Integer getNextBookId() { return nextBookId.getAndIncrement(); }
    public static void addBook(Book book) { books.put(book.getId(), book); }
    public static Book getBook(Integer id) { return books.get(id); }
    public static List<Book> getAllBooks() { return new ArrayList<>(books.values()); }
    public static void updateBook(Book book) { books.put(book.getId(), book); }
    public static void deleteBook(Integer id) { books.remove(id); }

    // Author operations
    public static Integer getNextAuthorId() { return nextAuthorId.getAndIncrement(); }
    public static void addAuthor(Author author) { authors.put(author.getId(), author); }
    public static Author getAuthor(Integer id) { return authors.get(id); }
    public static List<Author> getAllAuthors() { return new ArrayList<>(authors.values()); }
    public static void updateAuthor(Author author) { authors.put(author.getId(), author); }
    public static void deleteAuthor(Integer id) { authors.remove(id); }

    // Customer operations
    public static Integer getNextCustomerId() { return nextCustomerId.getAndIncrement(); }
    public static void addCustomer(Customer customer) { customers.put(customer.getId(), customer); }
    public static Customer getCustomer(Integer id) { return customers.get(id); }
    public static List<Customer> getAllCustomers() { return new ArrayList<>(customers.values()); }
    public static void updateCustomer(Customer customer) { customers.put(customer.getId(), customer); }
    public static void deleteCustomer(Integer id) { customers.remove(id); }

    // Cart operations
    public static Cart getCart(Integer customerId) { return carts.get(customerId); }
    public static void setCart(Integer customerId, Cart cart) {
        if (cart == null) {
            carts.remove(customerId);
        } else {
            carts.put(customerId, cart);
        }
    }

    // Order operations
    public static Integer getNextOrderId() { return nextOrderId.getAndIncrement(); }
    public static void addOrder(Integer customerId, Order order) {
        orders.computeIfAbsent(customerId, k -> new ArrayList<>()).add(order);
    }
    public static List<Order> getOrders(Integer customerId) {
        return orders.getOrDefault(customerId, new ArrayList<>());
    }
    /**
     * Finds a specific order for a customer by order ID.
     * Returns null if the customer or order is not found.
     */
    public static Order getOrder(Integer customerId, Integer orderId) {
        List<Order> customerOrders = orders.get(customerId);
        if (customerOrders != null) {
            for (Order order : customerOrders) {
                if (order.getId().equals(orderId)) {
                    return order;
                }
            }
        }
        return null;
    }
}