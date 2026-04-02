package com.id.cozy.home.cozystore.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PurchaseRequest(
        @NotNull(message = "productId wajib diisi")
        Long productId,
        @NotBlank(message = "buyerName wajib diisi")
        String buyerName,
        @NotNull(message = "quantity wajib diisi")
        @Min(value = 1, message = "quantity minimal 1")
        Integer quantity
) {
}
