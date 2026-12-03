package org.example.btth.models.dto.responses;

import org.example.btth.models.constants.OrderStatus;

import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        String customerName,
        Double amount,
        OrderStatus status,
        LocalDateTime createdAt
) {
}
