package com.id.cozy.home.cozystore.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PurchaseResponse(
        Long id,
        Long productId,
        String productName,
        String buyerName,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice,
        LocalDateTime purchasedAt
) {
}
