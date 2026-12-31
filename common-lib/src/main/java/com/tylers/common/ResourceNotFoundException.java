package com.tylers.common;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String productID) {
        super("Resource not found with product ID: " + productID);
    }
}
