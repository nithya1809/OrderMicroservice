package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Order;
import com.example.demo.service.OrderService;

/**
 * REST controller for managing orders.
 * Provides endpoints for creating, retrieving, and deleting orders.
 */
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * Retrieves all orders.
     *
     * @return a list of all orders
     */
    @GetMapping("/displayAll")
    public List<Order> getAll() {
        return orderService.getAllOrders();
    }

    /**
     * Retrieves an order by its ID.
     *
     * @param orderId the ID of the order to retrieve
     * @return the order corresponding to the provided ID
     */
    @GetMapping("/getById/{orderId}")
    public Order getById(@PathVariable("orderId") Long orderId) {
        return orderService.getById(orderId);
    }

    /**
     * Creates a new order with the given product name, quantity, and user details.
     *
     * @param productName the name of the product to order
     * @param quantity the quantity to order
     * @param userName the name of the user placing the order
     * @param userId the ID of the user placing the order
     * @return a confirmation message about the order creation
     */
    @PostMapping("/createOrder")
    public String createOrder(
            @RequestParam("productName") String productName,
            @RequestParam("quantity") int quantity,
            @RequestParam("userName") String userName,
            @RequestParam("userId") Long userId) {
        return orderService.createOrder(productName, quantity, userName, userId);
    }

    /**
     * Cancels (deletes) an order by its ID.
     *
     * @param id the ID of the order to cancel
     * @return the cancelled order details
     */
    @DeleteMapping("/deleteOrder/{id}")
    public Order cancelOrder(@PathVariable("id") Long id) {
        return orderService.cancelOrder(id);
    }
}
