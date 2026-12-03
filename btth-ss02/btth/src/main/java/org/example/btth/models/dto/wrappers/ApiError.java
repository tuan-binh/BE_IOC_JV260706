package org.example.btth.models.dto.wrappers;

import java.time.LocalDateTime;

public record ApiError<T>(
        LocalDateTime timestamp,
        int status,
        String error,
        T message,
        String path
) {
}
