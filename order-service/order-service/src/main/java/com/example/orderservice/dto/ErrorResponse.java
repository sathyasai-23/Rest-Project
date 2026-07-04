package com.example.orderservice.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ErrorResponse {

    private int status;
    private String code;
    private String message;
    private LocalDateTime timestamp;
}