package com.tylers.order_service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    private UUID orderId;
    private UUID productId;
    private int quantity;
    private OrderStatus orderStatus;
    private String customerEmail;
    private Instant createdAt;
    private BigDecimal totalPrice;

    enum OrderStatus {
        PENDING,CONFIRMED,FAILED
    }
}
