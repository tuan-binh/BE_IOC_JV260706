package org.example.productservice.models.dto.requests;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductReq(
        @NotBlank(message = "Name must be not empty")
        String name,

        @NotNull(message = "Price must be not empty")
        @Positive(message = "Price must be greater than 0")
        Double price,

        @NotNull(message = "Stock must be not empty")
        @Positive(message = "Stock must be greater than 0")
        Integer stock,

        Long categoryId
) {
}
