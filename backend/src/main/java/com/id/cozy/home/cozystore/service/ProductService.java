package com.id.cozy.home.cozystore.service;

import com.id.cozy.home.cozystore.entity.ProductEntity;
import com.id.cozy.home.cozystore.model.Product;
import java.util.List;
import org.springframework.stereotype.Service;
import com.id.cozy.home.cozystore.repository.ProductRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public List<Product> getProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::toModel)
                .toList();
    }

    private Product toModel(ProductEntity product) {
        return new Product(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getStock()
        );
    }
}
