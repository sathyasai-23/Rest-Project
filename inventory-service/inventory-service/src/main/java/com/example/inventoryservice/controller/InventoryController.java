package com.example.inventoryservice.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventoryservice.dto.InventoryRequest;
import com.example.inventoryservice.service.InventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

	private final InventoryService service;
	
	@PostMapping("/reserve")
	public ResponseEntity<String> reserve(@RequestBody InventoryRequest request)
	{
		service.reserve(request);
		
		return ResponseEntity.ok("Stock Reserved");
	}
	@PostMapping("/release")
	public ResponseEntity<String> release(@RequestBody InventoryRequest request)
	{
		service.release(request);
		
		return ResponseEntity.ok("Stock Released");
		
	}
}