package com.soumyait.payment.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.soumyait.payment.entity.Order;

public interface OrderRepository extends JpaRepository<Order, String>{
	Optional<Order> findByRazorpayOrderId(String razorpayOrderId);

}
