package com.swadhin.catalog.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank @Size(max = 150) String name,
        @NotBlank @Size(max = 500) String description,
        @NotNull @DecimalMin(value = "0.01") @Digits(integer = 10, fraction = 2) BigDecimal price,
        @NotBlank @Size(max = 80) String category,
        @NotNull @Min(0) Integer stockQuantity,
        Boolean active
) {
}
