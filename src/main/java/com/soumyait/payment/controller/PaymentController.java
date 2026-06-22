package com.soumyait.payment.controller;

import com.soumyait.payment.dto.CreateOrderRequest;
import com.soumyait.payment.dto.VerifyPaymentRequest;
import com.soumyait.payment.entity.Order;
import com.soumyait.payment.repository.OrderRepository;
import com.soumyait.payment.service.RazorpayService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*") // apna frontend port check kar lena
public class PaymentController {

    private final RazorpayService razorpayService;
    private final OrderRepository orderRepository;

    public PaymentController(RazorpayService razorpayService, OrderRepository orderRepository) {
        this.razorpayService = razorpayService;
        this.orderRepository = orderRepository;
    }

    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest request) {
        try {
            com.razorpay.Order rzpOrder =razorpayService.createRazorpayOrder(request.getAmount(), request.getCurrency());
            Order order = new Order();
            order.setRazorpayOrderId(rzpOrder.get("id"));
            order.setAmount(request.getAmount());
            order.setCurrency(request.getCurrency());
            order.setStatus("CREATED");
            orderRepository.save(order);

            Map<String, Object> response = new HashMap<>();
            response.put("orderId", rzpOrder.get("id"));   
            response.put("amount", request.getAmount());
            response.put("currency", request.getCurrency());
            response.put("keyId", razorpayService.getKeyId());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Order creation failed: " + e.getMessage()));
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody VerifyPaymentRequest request) {
        boolean isValid = razorpayService.verifySignature(
            request.getRazorpay_order_id(),
            request.getRazorpay_payment_id(),
            request.getRazorpay_signature()
        );

        if (isValid) {
            orderRepository.findByRazorpayOrderId(request.getRazorpay_order_id()).ifPresent(order -> {
                order.setRazorpayPaymentId(request.getRazorpay_payment_id());
                order.setStatus("PAID");
                orderRepository.save(order);
            });
            return ResponseEntity.ok(Map.of("status", "success"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("status", "verification_failed"));
        }
    }
}