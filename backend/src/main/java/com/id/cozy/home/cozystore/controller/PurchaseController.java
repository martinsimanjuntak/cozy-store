package com.id.cozy.home.cozystore.controller;

import com.id.cozy.home.cozystore.dto.PurchaseRequest;
import com.id.cozy.home.cozystore.dto.PurchaseResponse;
import com.id.cozy.home.cozystore.security.AuthenticatedUser;
import com.id.cozy.home.cozystore.service.PurchaseService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {

    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'PENJUAL')")
    public List<PurchaseResponse> getPurchases() {
        return purchaseService.getPurchases();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN', 'PENJUAL', 'PEMBELI')")
    public PurchaseResponse createPurchase(
            @Valid @RequestBody PurchaseRequest request,
            @AuthenticationPrincipal AuthenticatedUser authenticatedUser
    ) {
        return purchaseService.createPurchase(request, authenticatedUser);
    }
}
