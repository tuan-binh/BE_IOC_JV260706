package org.example.productservice.models.dto.responses;

import java.math.BigDecimal;

public record ProductResponse(Long id, String name, BigDecimal price, Integer stock, Long categoryId) {
}
