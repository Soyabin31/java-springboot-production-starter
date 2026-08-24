package com.swadhin.catalog.service;

import com.swadhin.catalog.dto.ProductRequest;
import com.swadhin.catalog.entity.Product;
import com.swadhin.catalog.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldCreateProduct() {
        ProductRequest request = new ProductRequest(
                "Laptop",
                "Developer laptop",
                new BigDecimal("100000.00"),
                "Electronics",
                10,
                true
        );

        Product saved = Product.builder()
                .id(1L)
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .category(request.category())
                .stockQuantity(request.stockQuantity())
                .active(true)
                .build();

        when(productRepository.save(any(Product.class))).thenReturn(saved);

        var result = productService.create(request);

        assertEquals(1L, result.id());
        assertEquals("Laptop", result.name());
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void shouldThrowWhenProductDoesNotExist() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                com.swadhin.catalog.exception.ResourceNotFoundException.class,
                () -> productService.findById(99L)
        );
    }
}
