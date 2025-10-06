package com.example.demo.dto;

/**
 * Data Transfer Object (DTO) for Product entity.
 * Used to transfer product data between layers without exposing the entity directly.
 */
public class ProductDTO {

    /**
     * Unique identifier of the product.
     */
    private Long id;

    /**
     * Name of the product.
     */
    private String name;

    /**
     * Price of the product.
     */
    private double price;

    /**
     * Available quantity of the product.
     */
    private int quantity;

    /**
     * Gets the product ID.
     * 
     * @return the product ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the product ID.
     * 
     * @param id the product ID to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the product name.
     * 
     * @return the product name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the product name.
     * 
     * @param name the product name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the product price.
     * 
     * @return the product price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the product price.
     * 
     * @param price the product price to set
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the quantity available for the product.
     * 
     * @return the quantity available
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity available for the product.
     * 
     * @param quantity the quantity to set
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
