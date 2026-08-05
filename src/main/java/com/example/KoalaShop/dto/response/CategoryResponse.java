package com.example.KoalaShop.dto.response;

import java.time.LocalDateTime;

public record CategoryResponse(
        Long id,
        String mainCategory,
        String subCategory,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
