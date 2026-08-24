package com.swadhin.catalog.controller;

import com.swadhin.catalog.dto.ProductResponse;
import com.swadhin.catalog.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.swadhin.catalog.security.JwtService;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @MockBean
    private JwtService jwtService;

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    void shouldReturnProducts() throws Exception {
        ProductResponse product = new ProductResponse(
                1L, "Keyboard", "Mechanical keyboard",
                new BigDecimal("4999.00"), "Electronics", 10,
                true, Instant.now(), Instant.now());

        when(productService.findAll(any()))
                .thenReturn(new PageImpl<>(List.of(product)));

        mockMvc.perform(get("/api/v1/products"))
                .andExpect(status().isUnauthorized());
    }
}
