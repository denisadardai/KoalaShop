package com.example.KoalaShop.dto.request;

public record CartItemRequest(
        Long productId,
        Integer quantity
) {
}

