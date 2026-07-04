package com.example.inventoryservice.service;

import org.springframework.stereotype.Service;

import com.example.inventoryservice.dto.InventoryRequest;
import com.example.inventoryservice.entity.Inventory;
import com.example.inventoryservice.repository.InventoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository repository;

    public void reserve(InventoryRequest request) {

        Inventory inventory =
                repository.findById(request.getProductId())
                          .orElseThrow();

        if (inventory.getAvailableQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        inventory.setAvailableQuantity(
            inventory.getAvailableQuantity() - request.getQuantity());

        repository.save(inventory);
    }

    public void release(InventoryRequest request) {

        Inventory inventory =
                repository.findById(request.getProductId())
                          .orElseThrow();

        inventory.setAvailableQuantity(
            inventory.getAvailableQuantity() + request.getQuantity());

        repository.save(inventory);
    }
}