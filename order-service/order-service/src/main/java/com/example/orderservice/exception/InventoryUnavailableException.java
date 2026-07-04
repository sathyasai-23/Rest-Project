package com.example.orderservice.exception;

public class InventoryUnavailableException extends RuntimeException{

	public InventoryUnavailableException(String massage)
	{
		super(massage);
	}
}
