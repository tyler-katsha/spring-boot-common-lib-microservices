package com.tylers.common;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record OrderPlacedEvent(
        @NotNull(message = "orderId is required") UUID orderId,
        @NotNull(message = "productId is required") UUID productId,
        @NotNull(message = "quantity is required") @Min(1) Integer quantity,
        @Email @NotBlank(message = "email is required") String customerEmail
) {
}
