
package com.example.orderservice.dto;

import jakarta.validation.constraints.*;

public class OrderRequest {

    @NotNull
    private Long productId;

    @Min(1)
    private Integer quantity;

    @Positive
    private Double amount;

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
    
    
}
