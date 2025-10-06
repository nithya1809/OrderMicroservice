package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;

/**
 * Entity class representing an Order in the system.
 * Maps to the "orders" table in the database.
 */
@Entity
@Table(name = "orders")
public class Order {

    /**
     * Unique identifier for the order.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    /**
     * ID of the user who placed the order.
     */
    @Column(nullable = false)
    private Long userId;

    /**
     * Name of the user who placed the order.
     */
    @Column(nullable = false)
    private String userName;

    /**
     * ID of the product ordered.
     */
    @Column(nullable = false)
    private Long productId;

    /**
     * Name of the product ordered.
     */
    @Column(nullable = false)
    private String productName;

    /**
     * Quantity of the product ordered.
     * Must be zero or positive.
     */
    @Column(nullable = false)
    @DecimalMin(value = "0", message = "Quantity cannot be less than zero")
    private int quantity;

    /**
     * Default no-args constructor.
     */
    public Order() {
    }

    /**
     * Constructs a new Order with specified user and product details.
     *
     * @param userId      ID of the user placing the order
     * @param userName    name of the user placing the order
     * @param productId   ID of the product ordered
     * @param productName name of the product ordered
     * @param quantity    quantity ordered
     */
    public Order(Long userId, String userName, Long productId, String productName, int quantity) {
        this.userId = userId;
        this.userName = userName;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
    }

    /**
     * Gets the user ID.
     *
     * @return the user ID who placed the order
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * Sets the user ID.
     *
     * @param userId the user ID to set
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * Gets the user name.
     *
     * @return the name of the user who placed the order
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Sets the user name.
     *
     * @param userName the name of the user to set
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * Gets the product ID.
     *
     * @return the ID of the product ordered
     */
    public Long getProductId() {
        return productId;
    }

    /**
     * Sets the product ID.
     *
     * @param productId the product ID to set
     */
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    /**
     * Gets the quantity ordered.
     *
     * @return the quantity of the product ordered
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity ordered.
     *
     * @param quantity the quantity to set
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the product name.
     *
     * @return the name of the product ordered
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Sets the product name.
     *
     * @param productName the name of the product to set
     */
    public void setProductName(String productName) {
        this.productName = productName;
    }

}
