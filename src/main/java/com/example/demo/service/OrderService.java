package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.ProductDTO;
import com.example.demo.exceptions.OrderNotFound;
import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepository;

/**
 * Service class for managing orders.
 * Handles business logic related to order creation, retrieval, and cancellation.
 * Communicates with Product microservice to manage product quantities.
 */
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    /**
     * Creates a new order for a product with the specified quantity and user details.
     * Retrieves product details from the Product microservice and reduces product quantity accordingly.
     *
     * @param productName the name of the product to order
     * @param quantity    the quantity to order
     * @param userName    the name of the user placing the order
     * @param userId      the ID of the user placing the order
     * @return a confirmation message upon successful order placement
     * @throws RuntimeException if the product is not found
     */
    public String createOrder(String productName, int quantity, String userName, Long userId) {
        // Use URI variables instead of manual encoding
        String productLookupUrl = "http://ProductMicroservice/products/findByName/{productName}";
        ResponseEntity<ProductDTO> response = restTemplate.getForEntity(productLookupUrl, ProductDTO.class, productName);
        ProductDTO product = response.getBody();

        if (product == null || product.getId() == null) {
            throw new RuntimeException("Product not found: " + productName);
        }

        String deductUrl = "http://ProductMicroservice/products/findByName/{productName}/reduceQuantity?quantity=" + quantity;
        restTemplate.put(deductUrl, null, productName);

        Order order = new Order();
        order.setProductId(product.getId());
        order.setProductName(productName);
        order.setQuantity(quantity);
        order.setUserName(userName);
        order.setUserId(userId);
        orderRepository.save(order);

        return "Order placed successfully!";
    }

    /**
     * Retrieves all orders from the repository.
     *
     * @return a list of all Order entities
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    /**
     * Retrieves an order by its unique ID.
     *
     * @param id the ID of the order to retrieve
     * @return the Order with the specified ID
     * @throws OrderNotFound if no order with the specified ID exists
     */
    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFound(id));
    }

    /**
     * Cancels an existing order by its ID.
     * Restores the product quantity by communicating with the Product microservice
     * and deletes the order from the repository.
     *
     * @param id the ID of the order to cancel
     * @return the canceled Order
     * @throws OrderNotFound if no order with the specified ID exists
     */
    public Order cancelOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFound(id));

        String productUrl = "http://ProductMicroservice/products/{productName}/restore?quantity=" + order.getQuantity();
        restTemplate.put(productUrl, null, order.getProductName());

        orderRepository.deleteById(id);
        return order;
    }
}
