package com.id.cozy.home.cozystore.config;

import com.id.cozy.home.cozystore.entity.ProductEntity;
import com.id.cozy.home.cozystore.repository.ProductRepository;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    @ConditionalOnProperty(prefix = "cozy-store", name = "seed-data", havingValue = "true", matchIfMissing = true)
    CommandLineRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() > 0) {
                return;
            }

            productRepository.save(new ProductEntity("Sofa Minimalis", "Furniture", new BigDecimal("3500000"), 5));
            productRepository.save(new ProductEntity("Meja Kopi Kayu", "Furniture", new BigDecimal("1250000"), 12));
            productRepository.save(new ProductEntity("Lampu Sudut", "Decor", new BigDecimal("450000"), 20));
        };
    }
}
