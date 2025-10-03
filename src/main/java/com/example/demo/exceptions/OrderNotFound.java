package com.example.demo.exceptions;


public class OrderNotFound extends RuntimeException{

	public OrderNotFound(String message) {
		super(message);
	}
	
	public OrderNotFound(Long id) {
		super("Order not found with id : "+id);
	}
}