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

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;
	
	@GetMapping("/displayAll")
	public List<Order> getAll(){
		return orderService.getAllOrders();
	}
	
	@GetMapping("/getById/{orderId}")
	public Order getById(@PathVariable("orderId") Long orderId) {
		return orderService.getById(orderId);
	}
	
	@PostMapping("/createOrder")
	public String createOrder(@RequestParam("productName")String productName,
			@RequestParam("quantity")int quantity,
			@RequestParam("userName")String userName,
			@RequestParam("userId")Long userId) {
		return orderService.createOrder(productName, quantity, userName, userId);
	}
	
	@DeleteMapping("/deleteOrder/{id}")
	public Order cancelOrder(@PathVariable("id") Long id) {
		return orderService.cancelOrder(id);
	}
	
}