package com.example.paymentservice.service;

import org.springframework.stereotype.Service;

import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.entity.PaymentStatus;
import com.example.paymentservice.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {
	
	private final PaymentRepository repository;

	public void pay(PaymentRequest request) {

        if (request.getAmount() > 1000) {
            throw new RuntimeException("Payment Failed");
        }

        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setAmount(request.getAmount());
        payment.setStatus(PaymentStatus.SUCCESS);

        repository.save(payment);
    }

    public void refund(PaymentRequest request) {

        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setAmount(request.getAmount());
        payment.setStatus(PaymentStatus.REFUNDED);

        repository.save(payment);
    }

	
}
