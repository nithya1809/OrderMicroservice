package com.example.demo.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(OrderNotFound.class)
	public ResponseEntity<String> handleOrderError(OrderNotFound ex){
		return new ResponseEntity("Order not found : "+ex.getMessage(),HttpStatus.NOT_FOUND);
	}

}