package com.example.KoalaShop.entity;

import lombok.Getter;

@Getter
public enum MainCategory {
    MEN("Men"),
    WOMEN("Women"),
    BABY_GIRLS("Baby girls (0-3)"),
    BABY_BOYS("Baby boys (0-3)"),
    GIRLS("Girls (3-10)"),
    BOYS("Boys (3-10)"),
    TEENAGE_GIRLS("Teenage girls (10-16)"),
    TEENAGE_BOYS("Teenage boys (10-16)");

    private final String displayName;

    MainCategory(String displayName) {
        this.displayName = displayName;
    }

}