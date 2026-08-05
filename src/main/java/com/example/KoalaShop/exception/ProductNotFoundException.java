package com.example.KoalaShop.exception;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException() {
        super(" Product not found.");
    }
}
