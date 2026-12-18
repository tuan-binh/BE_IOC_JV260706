package org.example.inventoryservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandlers {

    @ExceptionHandler(HttpNotFoundException.class)
    public ResponseEntity<?> handleNotFoundException(HttpNotFoundException ex) {
        return ResponseEntity.status(404).body(
                ex.getMessage()
        );
    }

}
