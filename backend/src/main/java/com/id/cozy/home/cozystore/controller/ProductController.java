package com.id.cozy.home.cozystore.controller;

import com.id.cozy.home.cozystore.model.Product;
import com.id.cozy.home.cozystore.service.ProductService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'PENJUAL', 'PEMBELI')")
    public List<Product> getProducts() {
        return productService.getProducts();
    }
}
