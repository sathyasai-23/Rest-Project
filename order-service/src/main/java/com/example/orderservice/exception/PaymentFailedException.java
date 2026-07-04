package com.example.orderservice.exception;


public class PaymentFailedException extends RuntimeException {

	public PaymentFailedException(String massage)
	{
		 super(massage);
	}
}
