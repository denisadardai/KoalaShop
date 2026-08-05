package com.example.KoalaShop.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer stockQuantity,
        String sku,
        Boolean active,
        BigDecimal weight,
        String imageUrl,
        String mainCategory,
        String subcategory,
        String brand,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}