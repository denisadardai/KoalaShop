package com.example.KoalaShop.dto.response;

import java.time.LocalDateTime;

public record CartItemResponse(
        Long id,
        Long productId,
        String productName,
        Integer quantity,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}

