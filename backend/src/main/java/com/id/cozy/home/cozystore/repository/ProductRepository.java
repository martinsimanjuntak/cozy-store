package com.id.cozy.home.cozystore.repository;

import com.id.cozy.home.cozystore.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
}
