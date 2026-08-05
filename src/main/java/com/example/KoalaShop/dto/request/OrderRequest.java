package com.example.KoalaShop.dto.request;

import java.math.BigDecimal;

public record OrderRequest(BigDecimal discount, BigDecimal shippingCost, PaymentMethod paymentMethod, AddressRequest shippingAddress) {
    public enum PaymentMethod {
        CREDIT_CARD,
        PAYPAL,
        CASH_ON_DELIVERY
    }
}
