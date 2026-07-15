package com.example.KoalaShop.dto.request;

public record OrderItemRequest(
        Long productId,
        Integer quantity
) {
}

