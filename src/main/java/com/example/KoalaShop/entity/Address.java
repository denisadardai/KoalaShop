package com.example.KoalaShop.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "addresses",
        indexes = {
                @Index(name = "idx_address_city", columnList = "city"),
                @Index(name = "idx_address_country", columnList = "country")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String country;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 100)
    private String county;

    @Column(nullable = false, length = 200)
    private String street;

    @Column(length = 20)
    private String streetNumber;

    @Column(length = 20)
    private String apartment;

    @Column(nullable = false, length = 20)
    private String postalCode;

    @Builder.Default
    @Column(nullable = false)
    private Boolean defaultAddress = false;

    @Column(nullable = false, length = 20)
    private String phoneNumber;

    @Column(nullable = false, length = 100)
    private String recipientFirstName;

    @Column(nullable = false, length = 100)
    private String recipientLastName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_address_user")
    )
    private User user;  // many addresses to one user
}