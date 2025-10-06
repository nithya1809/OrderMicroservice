package com.example.demo.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Global exception handler for order-related exceptions.
 * Catches and processes exceptions thrown during order processing,
 * returning appropriate HTTP responses.
 */
@RestControllerAdvice
public class GlobalException {

    /**
     * Handles OrderNotFound exceptions and returns a 404 Not Found response.
     *
     * @param ex the exception thrown when an order is not found
     * @return a ResponseEntity with an error message and HTTP status 404
     */
    @ExceptionHandler(OrderNotFound.class)
    public ResponseEntity<String> handleOrderError(OrderNotFound ex) {
        return new ResponseEntity<>("Order not found : " + ex.getMessage(), HttpStatus.NOT_FOUND);
    }

}
