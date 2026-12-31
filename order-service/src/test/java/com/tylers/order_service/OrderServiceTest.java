package com.tylers.order_service;

import com.tylers.common.ResourceNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    private final List<Order> mockOrders = new ArrayList<>(List.of(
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

    @InjectMocks
    private OrderService orderService;

    @DisplayName("Find all orders successfully")
    @Test
    void findAllOrdersSuccessfully(){

        var result = orderService.findAll(0,6,0);

        assertNotNull(result);
        assertNotNull(result.content());
        assertEquals(6,result.size());
        assertEquals(6,result.content().size());
        assertEquals(1,result.totalPages());
        assertTrue(result.last());
    }

    @DisplayName("Find all orders filter price greater than 1000")
    @Test
    void findAllOrdersFilterPriceGreaterThan1000(){

        var result = orderService.findAll(0,10,1000);

        assertNotNull(result);
        assertNotNull(result.content());
        assertEquals(3,result.content().size());
        assertEquals(10,result.size());
        assertEquals(1,result.totalPages());
        assertTrue(result.last());
    }

    @DisplayName("Find all orders filter price greater than 100_000 [No Orders]")
    @Test
    void findAllOrdersFilterPriceGreaterThan100000NoOrders(){
        var result = orderService.findAll(0,10,100_000);

        assertNotNull(result);
        assertNotNull(result.content());
        assertEquals(0,result.content().size());
        assertEquals(10,result.size());
        assertEquals(0,result.totalPages());
        assertTrue(result.last());
    }

    @DisplayName("Find Order By Id Successfully")
    @Test
    void findOrderById(){

        UUID orderId = orderService.findAll(0, 1, 0).content().get(0).getOrderId();

        var result = orderService.findOrderById(orderId);

        assertNotNull(result);
        assertEquals(orderId.toString(),result.getOrderId().toString());
        assertEquals(203.20,result.getTotalPrice().doubleValue());
        assertEquals("customer1@gmail.com",result.getCustomerEmail());

    }

    @DisplayName("Find Order By Id throws RNF")
    @Test
    void findOrderByIdThrowsRNF(){
        UUID doesntExistOrderId = UUID.randomUUID();

        assertThrows(ResourceNotFoundException.class,
                () -> orderService.findOrderById(doesntExistOrderId));
    }

    @DisplayName("Place Order Successfully")
    @Test
    void placeOrderSuccessfully(){
        CreateOrder request = new CreateOrder(UUID.randomUUID(),10,"customere@gmail.com");

        var result = orderService.placeOrder(request);

        assertNotNull(result.orderId());
        assertEquals(request.productId().toString(),result.productId().toString());
        assertEquals(10,result.quantity());
        assertEquals("customere@gmail.com",result.customerEmail());
    }

    @DisplayName("Place Order Failed [Input Field is null] throws ISE")
    @Test
    void placeOrderInputFieldIsNullThrowsISE(){

        assertThrows(IllegalStateException.class,
                () -> orderService.placeOrder(null));
    }
}