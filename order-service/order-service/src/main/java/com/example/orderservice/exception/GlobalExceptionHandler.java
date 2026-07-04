package com.example.orderservice.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.orderservice.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleOrderNotFoundException(OrderNotFoundException ex)
	{
		
		ErrorResponse response=  ErrorResponse.builder()
				.status(HttpStatus.NOT_FOUND.value())
				.code("Order Not found")
				.message(ex.getMessage())
				.timestamp(LocalDateTime.now())
				.build();
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(response);
	}
	@ExceptionHandler(PaymentFailedException.class)
	public ResponseEntity<ErrorResponse> handlePaymentException(PaymentFailedException ex)
	{
		
		ErrorResponse response=  ErrorResponse.builder()
				.status(HttpStatus.BAD_REQUEST.value())
				.code("Payment Failed")
				.message(ex.getMessage())
				.timestamp(LocalDateTime.now())
				.build();
		
		return ResponseEntity.badRequest().body(response);
	}
	
	@ExceptionHandler(InventoryUnavailableException.class)
	public ResponseEntity<ErrorResponse> handleInventoryException(InventoryUnavailableException ex)
	{
		
		ErrorResponse response=  ErrorResponse.builder()
				.status(HttpStatus.BAD_REQUEST.value())
				.code("Quantity is not available")
				.message(ex.getMessage())
				.timestamp(LocalDateTime.now())
				.build();
		
		return ResponseEntity.badRequest().body(response);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> genericExceptionHandler(Exception ex)
	{
	    ex.printStackTrace(); // 👈 Add this

	    System.out.println("Actual exception class: " + ex.getClass().getName());
		ErrorResponse response=  ErrorResponse.builder()
				.status(HttpStatus.INTERNAL_SERVER_ERROR.value())
				.code("INTERNAL_SERVER_ERROR")
				.message("Something went wrong.")
				.timestamp(LocalDateTime.now())
				.build();
		
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
		
	}

}
