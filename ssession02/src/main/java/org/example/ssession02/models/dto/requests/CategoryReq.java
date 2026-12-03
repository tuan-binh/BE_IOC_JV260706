package org.example.ssession02.models.dto.requests;

import jakarta.validation.constraints.NotBlank;

public record CategoryReq(
        @NotBlank(message = "Name must be not empty")
        String name,
        String description
) {
}
