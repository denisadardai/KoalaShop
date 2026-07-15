package com.example.KoalaShop.dto.request;

import java.util.List;

public record OrderRequest(
        String orderNumber,
        Long userId,
        Long addressId,
        List<OrderItemRequest> items
) {
}

