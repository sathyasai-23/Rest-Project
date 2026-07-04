package com.example.orderservice.service;

import org.springframework.stereotype.Service;


import com.example.orderservice.client.PaymentClient;
import com.example.orderservice.dto.PaymentRequest;
import com.example.orderservice.exception.PaymentFailedException;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentGatewayService {

	private final PaymentClient paymentClient;
	
	@Retry(
		    name = "paymentRetry",
		    fallbackMethod = "paymentFallback"
		)
    @CircuitBreaker(
        name = "payment-service",
        fallbackMethod = "paymentFallback"
    )
    public void processPayment(PaymentRequest request) {

        System.out.println("➡️ Calling Payment Service...");

        paymentClient.pay(request);
    }

    public void paymentFallback(
            PaymentRequest request,
            Throwable ex) {

        System.out.println("⚠️ Circuit Breaker Fallback Triggered");

        throw new PaymentFailedException(
                "Payment Service is unavailable.");
    }
}
