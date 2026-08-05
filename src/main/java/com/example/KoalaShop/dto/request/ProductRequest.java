package com.example.KoalaShop.dto.request;

import com.example.KoalaShop.entity.PriceCurrency;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        String description,
        BigDecimal price,
        PriceCurrency currency,
        Integer stockQuantity,
        String sku,
        BigDecimal weight,
        String unitOfMeasure,
        String imageUrl
) {
}