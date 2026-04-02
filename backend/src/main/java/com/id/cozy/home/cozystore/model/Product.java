package com.id.cozy.home.cozystore.model;

import java.math.BigDecimal;

public record Product(
        Long id,
        String name,
        String category,
        BigDecimal price,
        Integer stock
) {
}
