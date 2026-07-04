
package com.example.orderservice.service;

import org.springframework.stereotype.Service;

import com.example.orderservice.client.InventoryClient;
import com.example.orderservice.client.PaymentClient;
import com.example.orderservice.dto.InventoryRequest;
import com.example.orderservice.dto.OrderRequest;
import com.example.orderservice.dto.PaymentRequest;
import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderStatus;
import com.example.orderservice.exception.InventoryUnavailableException;
import com.example.orderservice.exception.OrderNotFoundException;
import com.example.orderservice.exception.PaymentFailedException;
import com.example.orderservice.repository.OrderRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class OrderService {
	
	private final OrderRepository repository;
	private final InventoryClient inventoryClient;
	private final PaymentGatewayService paymentGateway;
	
	public void createOrder(@Valid OrderRequest request) {

	    Order order = new Order();
	    
	    order.setProductId(request.getProductId());	    
	    order.setQuantity(request.getQuantity());
	    order.setAmount(request.getAmount());
	    order.setStatus(OrderStatus.PENDING);

	    repository.save(order);

	    InventoryRequest inventoryRequest = new InventoryRequest();
	    inventoryRequest.setProductId(request.getProductId());
	    inventoryRequest.setQuantity(request.getQuantity());

	    try {
	        // Reserve inventory ONCE
	        inventoryClient.reserve(inventoryRequest);
	    } catch (Exception ex) {
	    	
	    	throw new InventoryUnavailableException("Quantity Not Available");
	    }

	        // Process payment
	        PaymentRequest paymentRequest = new PaymentRequest();
	        paymentRequest.setOrderId(order.getId());
	        paymentRequest.setAmount(order.getAmount());
	     try {

	    	 paymentGateway.processPayment(paymentRequest);

	        // Success
	        order.setStatus(OrderStatus.CONFIRMED);
	        repository.save(order);

	    } catch (Exception ex) {

	        // Compensation
	        inventoryClient.release(inventoryRequest);

	        order.setStatus(OrderStatus.CANCELLED);
	        repository.save(order);

	        //throw new PaymentFailedException("Payment failed. Inventory restored and order cancelled.");
	        throw ex;
	    }
	}

	public Order getOrderById(Long id) {
	    return repository.findById(id)
	            .orElseThrow(() ->
	                new OrderNotFoundException(
	                    "Order with ID " + id + " not found"
	                ));
	}


}
