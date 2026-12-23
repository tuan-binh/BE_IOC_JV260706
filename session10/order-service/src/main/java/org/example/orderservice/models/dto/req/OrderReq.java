package org.example.orderservice.models.dto.req;

import jakarta.validation.constraints.*;

public record OrderReq(
        @NotBlank(message = "Customer Name must be not empty")
        String customerName,
        @NotBlank(message = "Email must be not empty")
        @Email(message = "Email is not valid")
        String email,
        @NotNull(message = "Total must be not empty")
        @Min(value = 1,message = "Total must be greater than 0")
        Double total
) {
}
