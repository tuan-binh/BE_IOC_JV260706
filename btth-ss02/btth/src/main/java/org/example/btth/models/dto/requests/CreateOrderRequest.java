package org.example.btth.models.dto.requests;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(
        @NotBlank(message = "Customer name must be not empty")
        String customerName,

        @NotNull(message = "Amount must be not empty")
        @Min(value = 1,message = "Amount must be greater than 0")
        Double amount,

        String privateNote
) {
}
