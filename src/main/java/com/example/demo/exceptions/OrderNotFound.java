package com.example.demo.exceptions;

/**
 * Exception thrown when an order with a specified identifier is not found.
 * Extends RuntimeException to indicate a runtime error condition.
 */
public class OrderNotFound extends RuntimeException {

    /**
     * Constructs a new OrderNotFound exception with the specified detail message.
     *
     * @param message the detail message explaining the exception
     */
    public OrderNotFound(String message) {
        super(message);
    }

    /**
     * Constructs a new OrderNotFound exception for the given order ID.
     *
     * @param id the ID of the order that was not found
     */
    public OrderNotFound(Long id) {
        super("Order not found with id : " + id);
    }
}
