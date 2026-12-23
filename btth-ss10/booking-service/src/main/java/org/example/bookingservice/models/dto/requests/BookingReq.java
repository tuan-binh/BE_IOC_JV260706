package org.example.bookingservice.models.dto.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.bookingservice.models.constants.BookingStatus;

public record BookingReq(
        @NotBlank(message = "Room Name must be not empty")
        String roomName,
        @NotBlank(message = "Customer Name must be not empty")
        String customerName,
        @NotBlank(message = "Email must be not empty")
        String email,
        @NotNull(message = "Status must be not empty")
        BookingStatus status
) {
}
