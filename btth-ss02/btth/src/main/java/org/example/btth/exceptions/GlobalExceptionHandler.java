package org.example.btth.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.example.btth.models.dto.wrappers.ApiError;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. validation
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError<?>> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String,String> errors = new HashMap<>();

        ex.getFieldErrors().forEach(err -> errors.put(err.getField(),err.getDefaultMessage()));

        return ResponseEntity.badRequest().body(
                new ApiError<>(
                        LocalDateTime.now(),
                        400,
                        "Validation Error",
                        errors,
                        request.getRequestURI()
                )
        );
    }

    // 2. not found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError<?>> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request) {
        return ResponseEntity.status(404).body(
                new ApiError<>(
                        LocalDateTime.now(),
                        404,
                        "Resource Not Found",
                        ex.getMessage(),
                        request.getRequestURI()
                )
        );
    }

    // 3. exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError<?>> handleException(Exception ex, HttpServletRequest request) {
        return ResponseEntity.status(500).body(
                new ApiError<>(
                        LocalDateTime.now(),
                        500,
                        "Internal Server Error",
                        ex.getMessage(),
                        request.getRequestURI()
                )
        );
    }

}
