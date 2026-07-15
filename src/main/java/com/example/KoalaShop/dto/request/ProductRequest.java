package com.example.KoalaShop.dto.request;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        String description,
        BigDecimal price,
        Integer stockQuantity,
        String sku,
        BigDecimal weight,
        String imageUrl,
        Long categoryId,
        Long brandId
) {
}