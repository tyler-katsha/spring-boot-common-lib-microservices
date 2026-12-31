package com.tylers.inventory_service;

import com.tylers.common.ApiResponse;
import com.tylers.common.PageResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Slf4j
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<Product>>> findAll(@RequestParam(name = "page",defaultValue = "0") int page, @RequestParam(name = "size", defaultValue = "10") int size){
        log.info("Requesting for all order's... page:[{}],size:[{}]",page,size);
        return ResponseEntity.ok(ApiResponse.ok(inventoryService.findAll(page,size)));
    }
    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<Product>> findProduct(@PathVariable UUID productId) {
        log.info("Finding product ID: {}",productId);
        return ResponseEntity.ok(ApiResponse.ok(inventoryService.findProduct(productId)));
    }
    @PostMapping("/reserve")
    public ResponseEntity<Void> reserveStock(@RequestParam("productId") UUID productId, @RequestParam("qty") int qty){

        log.info("Reserving stock... ID:[{}],QTY:[{}]",productId,qty);
        inventoryService.reserveStock(productId,qty);
        return ResponseEntity.ok()
                .build();
    }

    @PostMapping("/restock")
    public ResponseEntity<Void> restockInventory(@RequestParam("productId") UUID productId){

        inventoryService.restockInventory(productId);
        return ResponseEntity.ok()
                .build();
    }
}
