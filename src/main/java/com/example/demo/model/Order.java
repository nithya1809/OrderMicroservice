package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;

@Entity
@Table(name = "orders") 
public class Order {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long orderId;
	
	@Column(nullable=false)
	private Long userId;
	
	@Column(nullable=false)
	private String userName;
	
	@Column(nullable=false)
	private Long productId;
	
	@Column(nullable=false)
	private String productName;
	
	@Column(nullable=false)
	@DecimalMin(value="0",message="Quantity cannot be less than zero")
	private int quantity;
	
	public Order() {
		
	}
	
	public Order(Long userId, String userName, Long productId, String productName,int quantity) {
		this.userId = userId;
		this.userName = userName;
		this.productId = productId;
		this.productName = productName;
		this.quantity = quantity;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

}