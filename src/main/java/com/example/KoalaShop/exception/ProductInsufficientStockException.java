package com.example.KoalaShop.exception;

public class ProductInsufficientStockException extends RuntimeException {

    public ProductInsufficientStockException(String productName) {
        super("The requested product " + productName + " has insufficient stock.");
    }
}
