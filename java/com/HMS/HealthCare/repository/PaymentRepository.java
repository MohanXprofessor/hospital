package com.HMS.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HMS.HealthCare.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>{

	
	    Payment findByOrderId(String orderId);
	
}
