package com.example.KoalaShop.dto.request;

import com.example.KoalaShop.entity.MainCategory;
import com.example.KoalaShop.entity.Subcategory;

public record CategoryRequest(
        MainCategory mainCategory,
        Subcategory subcategory
) {
}