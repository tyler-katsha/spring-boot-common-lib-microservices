package com.tylers.inventory_service;

import com.tylers.common.ApiResponse;
import com.tylers.common.InsufficientStockException;
import com.tylers.common.PageResponse;
import com.tylers.common.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final List<Product> products = new ArrayList<>(List.of(
            Product.builder()
                    .productId(UUID.randomUUID())
                    .name("Product 1")
                    .stockQuantity(10)
                    .build(),
            Product.builder()
                    .productId(UUID.randomUUID())
                    .name("Product 2")
                    .stockQuantity(34)
                    .build(),
            Product.builder()
                    .productId(UUID.randomUUID())
                    .name("Product 3")
                    .stockQuantity(2)
                    .build(),
            Product.builder()
                    .productId(UUID.randomUUID())
                    .name("Product 4")
                    .stockQuantity(50)
                    .build(),
            Product.builder()
                    .productId(UUID.randomUUID())
                    .name("Product 5")
                    .stockQuantity(1000)
                    .build()
    ));

    public Product findProduct(UUID productId) {
        for(Product product:products) {
            if(product.getProductId() == productId) {
                return product;
            }
        }

        throw new ResourceNotFoundException(productId.toString());
    }

    public void reserveStock(UUID productId, int qty) {

        Product product = findProduct(productId);

        if (qty > product.getStockQuantity()) {
            restockInventory(productId);
            throw new InsufficientStockException(productId.toString());
        }

        product.setStockQuantity(product.getStockQuantity() - qty);

    }

    public void restockInventory(UUID productId) {

        Product product = findProduct(productId);

        product.setStockQuantity(50);
    }

    public PageResponse<Product> findAll(int page, int size) {
        return PageResponse.of(products,page,size);
    }
}
