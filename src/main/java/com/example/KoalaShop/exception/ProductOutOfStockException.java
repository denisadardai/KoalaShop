package com.example.KoalaShop.exception;

public class ProductOutOfStockException extends RuntimeException {

    public ProductOutOfStockException() {
        super("The requested product is out of stock.");
    }
}

