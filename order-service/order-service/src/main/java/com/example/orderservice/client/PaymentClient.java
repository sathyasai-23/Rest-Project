package com.example.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.orderservice.dto.PaymentRequest;

@FeignClient(
	    name = "payment-service",
	    url = "http://localhost:8082"
	)
	public interface PaymentClient {

	    @PostMapping("/api/payment/pay")
	    void pay(@RequestBody PaymentRequest request);

	    @PostMapping("/api/payment/refund")
	    void refund(@RequestBody PaymentRequest request);
	}
