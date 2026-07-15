package com.example.KoalaShop.dto.response;

import java.math.BigDecimal;

public record OrderItemResponse(
        Long id,
        Long productId,
        String productName,
        String productSku,
        String brandName,
        String categoryName,
        BigDecimal weight,
        BigDecimal unitPrice,
        Integer quantity,
        BigDecimal subtotal
) {
}

