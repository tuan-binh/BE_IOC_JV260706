package org.example.ssession02.models.dto.wrapper;

public record ApiResponse<T>(
        T data,
        int status,
        String message
) {
}
