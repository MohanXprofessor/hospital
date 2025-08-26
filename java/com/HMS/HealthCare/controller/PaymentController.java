package com.HMS.HealthCare.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HMS.HealthCare.entity.Payment;
import com.HMS.HealthCare.services.PaymentService;


@RestController
@RequestMapping("/api/payment")
public class PaymentController {

	@Autowired
    private PaymentService razorpayService;

    // ✅ Create Order
    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody Map<String, Object> data) {
        try {
            double amount = Double.parseDouble(data.get("amount").toString());
            Map<String, Object> order = razorpayService.createOrder(amount);
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Order creation failed: " + e.getMessage());
        }
    }

    // ✅ Save Payment Details (Verification)
    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody Map<String, Object> payload) {
        try {
            String paymentId = (String) payload.get("razorpay_payment_id");
            String orderId = (String) payload.get("razorpay_order_id");
            String status = (String) payload.get("status");
            String currency = (String) payload.get("currency");
            int amount = ((Number) payload.get("amount")).intValue();

            Payment savedPayment = razorpayService.savePaymentDetails(paymentId, orderId, status, currency, amount);

            Map<String, Object> response = new HashMap();
            response.put("message", "Payment verified and saved");
            response.put("payment", savedPayment);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Payment verification failed: " + e.getMessage());
        }
    }
}
