package com.id.cozy.home.cozystore.service;

import com.id.cozy.home.cozystore.dto.PurchaseRequest;
import com.id.cozy.home.cozystore.dto.PurchaseResponse;
import com.id.cozy.home.cozystore.entity.ProductEntity;
import com.id.cozy.home.cozystore.entity.PurchaseEntity;
import com.id.cozy.home.cozystore.repository.ProductRepository;
import com.id.cozy.home.cozystore.repository.PurchaseRepository;
import com.id.cozy.home.cozystore.security.AuthenticatedUser;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PurchaseService {

    private final ProductRepository productRepository;
    private final PurchaseRepository purchaseRepository;
    private final AuditLogService auditLogService;

    public PurchaseService(
            ProductRepository productRepository,
            PurchaseRepository purchaseRepository,
            AuditLogService auditLogService
    ) {
        this.productRepository = productRepository;
        this.purchaseRepository = purchaseRepository;
        this.auditLogService = auditLogService;
    }

    @Transactional
    public PurchaseResponse createPurchase(PurchaseRequest request, AuthenticatedUser authenticatedUser) {
        ProductEntity product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produk tidak ditemukan"));

        if (product.getStock() < request.quantity()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stok produk tidak mencukupi");
        }

        product.reduceStock(request.quantity());

        BigDecimal totalPrice = product.getPrice().multiply(BigDecimal.valueOf(request.quantity()));
        PurchaseEntity savedPurchase = purchaseRepository.save(
                new PurchaseEntity(product, request.buyerName().trim(), request.quantity(), product.getPrice(), totalPrice)
        );
        auditLogService.log(
                "PURCHASE_CREATED",
                authenticatedUser.getFullName() + " [" + authenticatedUser.getRole() + "]",
                "Purchase",
                savedPurchase.getId(),
                buildAuditDetails(product, savedPurchase)
        );

        return toResponse(savedPurchase);
    }

    @Transactional(readOnly = true)
    public List<PurchaseResponse> getPurchases() {
        return purchaseRepository.findAllByOrderByPurchasedAtDesc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PurchaseResponse toResponse(PurchaseEntity purchase) {
        return new PurchaseResponse(
                purchase.getId(),
                purchase.getProduct().getId(),
                purchase.getProduct().getName(),
                purchase.getBuyerName(),
                purchase.getQuantity(),
                purchase.getUnitPrice(),
                purchase.getTotalPrice(),
                purchase.getPurchasedAt()
        );
    }

    private String buildAuditDetails(ProductEntity product, PurchaseEntity purchase) {
        return "productId=" + product.getId()
                + ", productName=" + product.getName()
                + ", quantity=" + purchase.getQuantity()
                + ", unitPrice=" + purchase.getUnitPrice()
                + ", totalPrice=" + purchase.getTotalPrice()
                + ", remainingStock=" + product.getStock();
    }
}
