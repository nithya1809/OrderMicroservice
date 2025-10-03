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

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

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

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFound(id));
    }

    public Order cancelOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFound(id));

        String productUrl = "http://ProductMicroservice/products/{productName}/restore?quantity=" + order.getQuantity();
        restTemplate.put(productUrl, null, order.getProductName());

        orderRepository.deleteById(id);
        return order;
    }
}