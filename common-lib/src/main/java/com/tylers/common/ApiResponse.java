package com.tylers.common;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.Instant;

public record ApiResponse<T>(
        @NotBlank(message = "status is required") String status,
        @NotNull(message = "data is required") T data,
        @NotNull(message = "timestamp is required") @PastOrPresent(message = "timestamp must be from the past and not the future") Instant timestamp
) {

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>("SUCCESS",data,Instant.now());
    }

    public static ApiResponse<String> error(String message) {
        return new ApiResponse<>("ERROR",message,Instant.now());
    }
}
