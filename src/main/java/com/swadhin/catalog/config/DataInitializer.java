package com.swadhin.catalog.config;

import com.swadhin.catalog.entity.Product;
import com.swadhin.catalog.repository.ProductRepository;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;


@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    @Bean
    CommandLineRunner seedProducts(ProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(Product.builder()
                        .name("Mechanical Keyboard")
                        .description("Compact mechanical keyboard for developers")
                        .price(new BigDecimal("4999.00"))
                        .category("Electronics")
                        .stockQuantity(25)
                        .active(true)
                        .build());

                repository.save(Product.builder()
                        .name("Developer Notebook")
                        .description("Hardcover engineering notebook")
                        .price(new BigDecimal("699.00"))
                        .category("Stationery")
                        .stockQuantity(100)
                        .active(true)
                        .build());
            }
        };
    }
}
