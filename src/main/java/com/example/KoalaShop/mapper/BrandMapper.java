package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.BrandRequest;
import com.example.KoalaShop.dto.response.BrandResponse;
import com.example.KoalaShop.entity.Brand;

public final class BrandMapper {

    private BrandMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static BrandResponse toResponse(Brand brand) {
        if (brand == null) {
            return null;
        }

        return new BrandResponse(
                brand.getId(),
                brand.getName(),
                brand.getDescription(),
                brand.getCreatedAt(),
                brand.getUpdatedAt()
        );
    }

    public static Brand toEntity(BrandRequest request) {
        if (request == null) {
            return null;
        }

        return Brand.builder()
                .name(request.name())
                .description(request.description())
                .build();
    }

    public static void update(Brand brand, BrandRequest request) {
        brand.setName(request.name());
        brand.setDescription(request.description());
    }
}

