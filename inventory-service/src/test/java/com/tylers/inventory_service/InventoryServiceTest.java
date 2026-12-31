package com.tylers.inventory_service;

import com.tylers.common.InsufficientStockException;
import com.tylers.common.ResourceNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @InjectMocks
    private InventoryService inventoryService;

    @DisplayName("Find by product id Successfully")
    @Test
    void findByProductIdSuccessfully(){

        UUID existingProductId = inventoryService.findAll(0,10)
                .content()
                .getFirst()
                .getProductId();

        var result = inventoryService.findProduct(existingProductId);

        assertNotNull(result);
        assertEquals(existingProductId,result.getProductId());
        assertEquals("Product 1",result.getName());
        assertEquals(10,result.getStockQuantity());
    }

    @DisplayName("Find by product id throws RNF")
    @Test
    void findByProductIdThrowsRNF(){

        assertThrows(ResourceNotFoundException.class,
                () -> inventoryService.findProduct(UUID.randomUUID()));
    }

    @DisplayName("Find all products successfully")
    @Test
    void findAllProductsSuccessfully(){

        var result = inventoryService.findAll(0,5);

        assertNotNull(result);
        assertNotNull(result.content());
        assertEquals(5,result.size());
        assertEquals(5,result.content().size());
        assertEquals(1,result.totalPages());
        assertTrue(result.last());
    }

    @DisplayName("Find all products [No content]")
    @Test
    void findAllProductsNoContent(){

        var result = inventoryService.findAll(0,10);

        assertNotNull(result);
        assertNotNull(result.content());
        assertEquals(5,result.content().size());
        assertEquals(10,result.size());
        assertEquals(1,result.totalPages());
        assertTrue(result.last());
    }

    @DisplayName("Reserve Stock Successfully")
    @Test
    void reserveStockSuccessfully(){
        UUID existingProductId = inventoryService.findAll(0,10)
                .content()
                .getFirst()
                .getProductId();

        inventoryService.reserveStock(existingProductId,10);

        var result = inventoryService.findProduct(existingProductId);

        assertNotNull(result);
        assertEquals(0,result.getStockQuantity());
    }

    @DisplayName("Reserve Stock throws ISSE")
    @Test
    void reserveStockThrowsISSE(){

        UUID existingProductId = inventoryService.findAll(0,10)
                .content()
                .getFirst()
                .getProductId();

        assertThrows(InsufficientStockException.class,
                () -> inventoryService.reserveStock(existingProductId,11));
    }

    @DisplayName("Reserve Stock throws RNF")
    @Test
    void reserveStockThrowsRNF(){
        assertThrows(ResourceNotFoundException.class,
                () -> inventoryService.reserveStock(UUID.randomUUID(),10));
    }

    @DisplayName("Restock inventory successfully")
    @Test
    void restockInventorySuccessfully(){
        UUID existingProductId = inventoryService.findAll(0,10)
                .content()
                .getFirst()
                .getProductId();

        assertThrows(InsufficientStockException.class,
                () -> inventoryService.reserveStock(existingProductId,11));

        var result = inventoryService.findProduct(existingProductId);

        assertNotNull(result);
        assertEquals(50,result.getStockQuantity());
    }

    @DisplayName("Restock inventory throws RNF")
    @Test
    void restockInventoryThrowsRNF(){

        assertThrows(ResourceNotFoundException.class,
                () -> inventoryService.restockInventory(UUID.randomUUID()));
    }
}