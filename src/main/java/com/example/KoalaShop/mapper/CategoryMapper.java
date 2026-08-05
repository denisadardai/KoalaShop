package com.example.KoalaShop.mapper;

import com.example.KoalaShop.dto.request.CategoryRequest;
import com.example.KoalaShop.dto.response.CategoryResponse;
import com.example.KoalaShop.entity.Category;

public final class CategoryMapper {

    private CategoryMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static CategoryResponse toResponse(Category category) {

        if (category == null) {
            return null;
        }

        return new CategoryResponse(
                category.getId(),
                category.getMainCategory().getDisplayName(),
                category.getSubcategory().getDisplayName(),
                category.getCreatedAt(),
                category.getUpdatedAt()
        );
    }

    public static Category toEntity(CategoryRequest request) {

        if (request == null) {
            return null;
        }

        return Category.builder()
                .mainCategory(request.mainCategory())
                .subcategory(request.subcategory())
                .build();
    }

//    public static void update(Category category,
//                              CategoryRequest request) {
//
//        category.setName(request.name());
//        category.setDescription(request.description());
//    }
}