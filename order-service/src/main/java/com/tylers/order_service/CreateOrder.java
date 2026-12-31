package com.tylers.order_service;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateOrder(
        @NotBlank(message = "productId is required") UUID productId,
        @NotNull(message = "quantity is required") @Min(1) Integer quantity,
        @Email @NotBlank(message = "customerEmail is required")  String customerEmail
) {}
