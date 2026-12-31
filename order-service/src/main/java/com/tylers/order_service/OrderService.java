package com.tylers.order_service;

import com.tylers.common.OrderPlacedEvent;
import com.tylers.common.PageResponse;
import com.tylers.common.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>(List.of(
            Order.builder()
                    .orderId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .createdAt(Instant.now())
                    .totalPrice(new BigDecimal("203.20"))
                    .customerEmail("customer1@gmail.com")
                    .orderStatus(Order.OrderStatus.PENDING)
                    .build(),
            Order.builder()
                    .orderId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .createdAt(Instant.now())
                    .totalPrice(new BigDecimal("1000.87"))
                    .customerEmail("customer2@gmail.com")
                    .orderStatus(Order.OrderStatus.CONFIRMED)
                    .build(),
            Order.builder()
                    .orderId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .createdAt(Instant.now())
                    .totalPrice(new BigDecimal("503.24"))
                    .customerEmail("customer3@gmail.com")
                    .orderStatus(Order.OrderStatus.FAILED)
                    .build(),
            Order.builder()
                    .orderId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .createdAt(Instant.now())
                    .totalPrice(new BigDecimal("150.99"))
                    .customerEmail("customer4@gmail.com")
                    .orderStatus(Order.OrderStatus.CONFIRMED)
                    .build(),
            Order.builder()
                    .orderId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .createdAt(Instant.now())
                    .totalPrice(new BigDecimal("34223.34"))
                    .customerEmail("customer5@gmail.com")
                    .orderStatus(Order.OrderStatus.PENDING)
                    .build(),
            Order.builder()
                    .orderId(UUID.randomUUID())
                    .productId(UUID.randomUUID())
                    .createdAt(Instant.now())
                    .totalPrice(new BigDecimal("23102.34"))
                    .customerEmail("customer6@gmail.com")
                    .orderStatus(Order.OrderStatus.PENDING)
                    .build()
    ));

    public PageResponse<Order> findAll(int page,int size, double filterPrice){

        List<Order> filteredOrders = orders.stream()
                .filter(o -> o.getTotalPrice().doubleValue() > filterPrice)
                .toList();
        return PageResponse.of(filteredOrders,page,size);
    }

    public Order findOrderById(UUID orderId) {

        for(Order order:orders) {
            if(order.getOrderId() == orderId) {
                return order;
            }
        }
        throw new ResourceNotFoundException(orderId.toString());
    }

    public OrderPlacedEvent placeOrder(CreateOrder request) {

        if(request == null)
            throw new IllegalStateException("Request cant be empty");
        Order order = Order.builder()
                .orderId(UUID.randomUUID())
                .productId(request.productId())
                .quantity(request.quantity())
                .orderStatus(Order.OrderStatus.PENDING)
                .customerEmail(request.customerEmail())
                .createdAt(Instant.now())
                .totalPrice(new BigDecimal("1000.00"))
                .build();

        orders.add(order);

        return new OrderPlacedEvent(
                order.getOrderId(),
                order.getProductId(),
                order.getQuantity(),
                order.getCustomerEmail());
    }
}
