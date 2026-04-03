package com.id.cozy.home.cozystore.config;

import com.id.cozy.home.cozystore.entity.ProductEntity;
import com.id.cozy.home.cozystore.entity.RoleEntity;
import com.id.cozy.home.cozystore.entity.UserEntity;
import com.id.cozy.home.cozystore.repository.ProductRepository;
import com.id.cozy.home.cozystore.repository.RoleRepository;
import com.id.cozy.home.cozystore.repository.UserRepository;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    @ConditionalOnProperty(prefix = "cozy-store", name = "seed-data", havingValue = "true", matchIfMissing = true)
    CommandLineRunner seedProducts(
            ProductRepository productRepository,
            RoleRepository roleRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            RoleEntity adminRole = roleRepository.findByCode("ADMIN")
                    .orElseGet(() -> roleRepository.save(new RoleEntity("ADMIN", "Administrator")));
            RoleEntity sellerRole = roleRepository.findByCode("PENJUAL")
                    .orElseGet(() -> roleRepository.save(new RoleEntity("PENJUAL", "Penjual")));
            RoleEntity buyerRole = roleRepository.findByCode("PEMBELI")
                    .orElseGet(() -> roleRepository.save(new RoleEntity("PEMBELI", "Pembeli")));

            userRepository.findByUsername("admin")
                    .orElseGet(() -> userRepository.save(
                            new UserEntity("admin", "Admin Cozy", passwordEncoder.encode("admin123"), true, adminRole)
                    ));
            userRepository.findByUsername("penjual")
                    .orElseGet(() -> userRepository.save(
                            new UserEntity("penjual", "Penjual Cozy", passwordEncoder.encode("penjual123"), true, sellerRole)
                    ));
            userRepository.findByUsername("pembeli")
                    .orElseGet(() -> userRepository.save(
                            new UserEntity("pembeli", "Pembeli Cozy", passwordEncoder.encode("pembeli123"), true, buyerRole)
                    ));

            if (productRepository.count() > 0) {
                return;
            }

            productRepository.save(new ProductEntity("Sofa Minimalis", "Furniture", new BigDecimal("3500000"), 5));
            productRepository.save(new ProductEntity("Meja Kopi Kayu", "Furniture", new BigDecimal("1250000"), 12));
            productRepository.save(new ProductEntity("Lampu Sudut", "Decor", new BigDecimal("450000"), 20));
        };
    }
}
