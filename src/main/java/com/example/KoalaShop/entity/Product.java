package com.example.KoalaShop.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(
        name = "products",
        indexes = {
                @Index(name = "idx_product_name", columnList = "name"),
                @Index(name = "idx_product_sku", columnList = "sku"),
                @Index(name = "idx_product_price", columnList = "price")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_product_sku", columnNames = "sku")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 5000)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stockQuantity;

    @Column(nullable = false, length = 100)
    private String sku;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true; //pt soft delete (cand e false e disabled - nu mai e pe stoc)
    /**
     * Greutatea în kilograme.
     * Exemplu:
     * 0.250 = 250 g
     * 1.500 = 1.5 kg
     */
    @Column(precision = 8, scale = 3)
    private BigDecimal weight;

    /**
     * URL-ul imaginii principale.
     */
    @Column(length = 1000)
    private String imageUrl;

    @Version
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "category_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_product_category")
    )
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "brand_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_product_brand")
    )
    private Brand brand;
}