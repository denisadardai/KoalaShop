package com.example.KoalaShop.entity;

import lombok.Getter;

@Getter
public enum Subcategory {
    CLOTHING("Clothing"),
    FOOTWEAR("Footwear"),
    ACCESSORIES("Accessories"),
    TOYS("Toys");

    private final String displayName;

    Subcategory(String displayName) {
        this.displayName = displayName;
    }

}