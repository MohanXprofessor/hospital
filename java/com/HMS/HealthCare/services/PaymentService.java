package com.HMS.HealthCare.services;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.HMS.HealthCare.entity.Payment;
import com.HMS.HealthCare.repository.PaymentRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@Service
public class PaymentService {

	  @Value("${razorpay.key_id}")
	    private String keyId;

	    @Value("${razorpay.key_secret}")
	    private String keySecret;

	    private final PaymentRepository paymentRepo;

	    public PaymentService(PaymentRepository paymentRepo) {
	        this.paymentRepo = paymentRepo;
	    }

	    public Map<String, Object> createOrder(double amount) throws RazorpayException {
	        RazorpayClient client = new RazorpayClient(keyId, keySecret);

	        JSONObject orderRequest = new JSONObject();
	        orderRequest.put("amount", Math.round(amount * 100)); // in paise
	        orderRequest.put("currency", "INR");
	        orderRequest.put("receipt", "txn_" + System.currentTimeMillis());
	        orderRequest.put("payment_capture", true);

	        Order order = client.orders.create(orderRequest);

	        Map<String, Object> response = new HashMap();
	        response.put("id", order.get("id"));
	        response.put("amount", order.get("amount"));
	        response.put("currency", order.get("currency"));
	        response.put("receipt", order.get("receipt"));
	        response.put("status", order.get("status"));

	        return response;
	    }

	    public Payment savePaymentDetails(String paymentId, String orderId, String status, String currency, int amount) {
	        Payment payment = new Payment();
	        payment.setPaymentId(paymentId);
	        payment.setOrderId(orderId);
	        payment.setStatus(status);
	        payment.setCurrency(currency);
	        payment.setAmount(amount);
	        payment.setCreatedAt(LocalDateTime.now());

	        return paymentRepo.save(payment);
	    }
}
