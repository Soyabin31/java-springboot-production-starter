package com.swadhin.catalog.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        String category,
        Integer stockQuantity,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {
}
