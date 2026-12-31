package com.tylers.order_service;

import com.tylers.common.OrderPlacedEvent;
import com.tylers.common.PageResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tylers.common.ApiResponse;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final RestClient restClient;
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> placeOrder(@RequestBody CreateOrder request) {

        log.info("Creating order for product {}", request.productId());
        restClient.post()
                .uri("http://localhost:8082/api/inventory/reserve?productId={id}&qty={qty}",
                        request.productId(),request.quantity())
                .retrieve()
                .toBodilessEntity();

        OrderPlacedEvent event =  orderService.placeOrder(request);

        ApiResponse<?> response = restClient.post()
                .uri("http://localhost:8083/api/notifications/order-placed")
                .contentType(MediaType.APPLICATION_JSON)
                .body(event)
                .retrieve()
                .body(ApiResponse.class);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<Order>>> findAll(@RequestParam(name = "page",defaultValue = "0") int page, @RequestParam(name = "size",defaultValue = "10") int size,@RequestParam(name = "price", defaultValue = "0") double filterPrice){
        log.info("Requesting for all order's... page:[{}],size:[{}],price:[{}]",page,size,filterPrice);
        return ResponseEntity.ok(ApiResponse.ok(orderService.findAll(page,size,filterPrice)));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<Order>> findOrderById(@PathVariable UUID orderId) {
        log.info("Finding order... {}",orderId);
        return ResponseEntity.ok(ApiResponse.ok(orderService.findOrderById(orderId)));
    }
}
