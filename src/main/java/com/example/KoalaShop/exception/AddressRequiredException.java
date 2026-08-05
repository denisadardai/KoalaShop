package com.example.KoalaShop.exception;

public class AddressRequiredException extends RuntimeException {

    public AddressRequiredException() {
        super("A shipping address is required before placing an order.");
    }
}