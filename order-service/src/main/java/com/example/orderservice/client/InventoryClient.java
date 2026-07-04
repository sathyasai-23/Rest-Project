package com.example.orderservice.client;

import com.example.orderservice.dto.InventoryRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
    name = "inventory-service",
    url = "http://localhost:8081"
)
public interface InventoryClient {

    @PostMapping("/api/inventory/reserve")
    void reserve(@RequestBody InventoryRequest request);

    @PostMapping("/api/inventory/release")
    void release(@RequestBody InventoryRequest request);
}