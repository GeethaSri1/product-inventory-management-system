package com.example.ProductInventoryManagementSystem.exceptions;

public class ProductDuplicateException extends RuntimeException {
    public ProductDuplicateException(String message) {
        super(message);
    }
}
