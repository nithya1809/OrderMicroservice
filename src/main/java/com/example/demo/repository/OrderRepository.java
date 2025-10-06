package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Order;

/**
 * Repository interface for Order entities.
 * Extends JpaRepository to provide CRUD operations and
 * database access methods for Order objects.
 */
public interface OrderRepository extends JpaRepository<Order, Long> {

}
