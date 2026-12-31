package com.tylers.common;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String productID) {
        super("Insufficient stock for product: " + productID);
    }
}
