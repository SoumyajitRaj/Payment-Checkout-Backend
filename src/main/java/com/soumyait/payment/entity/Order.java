package com.soumyait.payment.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
	    @Id
	    private String orderId;

	    private String razorpayOrderId;
	    private String razorpayPaymentId;
	    private Integer amount;
	    private String currency;
	    private String status;
	    private LocalDateTime createdAt = LocalDateTime.now();

	    @PrePersist
	    public void generateId() {
	        this.orderId = UUID.randomUUID().toString();
	    }

}
