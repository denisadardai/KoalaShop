package com.example.KoalaShop.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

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
@SQLDelete(sql = """
    UPDATE products
    SET deleted = true
    WHERE id = ?
    """)
@SQLRestriction("deleted = false")
public class Product extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 5000)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private PriceCurrency currency;

    @Column(nullable = false)
    private Integer stockQuantity;

    @Column(nullable = false, length = 100)
    private String sku;

    @Builder.Default
    @Column(nullable = false)
    private Boolean active = true; //pt out of stock (cand e false e disabled - nu mai e pe stoc)

    @Column(nullable = false)
    @Builder.Default
    private Boolean deleted = false;
    /**
     * Greutatea în kilograme.
     * Exemplu:
     * 0.250 = 250 g
     * 1.500 = 1.5 kg
     */
    @Column(precision = 8, scale = 3)
    private BigDecimal weight;

    @Column(nullable = false, length = 100)
    private String unitOfMeasure; // unitatea de masura (ex: kg, g)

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

    @Enumerated(EnumType.STRING)
    private Brand brand;
}