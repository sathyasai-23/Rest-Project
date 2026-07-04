
package com.example.paymentservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.service.PaymentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

	private final PaymentService paymentService;
	
	@PostMapping("/pay")
	public String pay(@RequestBody PaymentRequest request)
	{
		paymentService.pay(request);
		
		return ("Payment successfull");
	}
	@PostMapping("/refund")
	public String refund(@RequestBody PaymentRequest request)
	{
		paymentService.refund(request);
		
		return ("refund completed");
	}
	
	@GetMapping("/test")
	public String test() {
	    return "Payment Service Working!";
	}
	
}
