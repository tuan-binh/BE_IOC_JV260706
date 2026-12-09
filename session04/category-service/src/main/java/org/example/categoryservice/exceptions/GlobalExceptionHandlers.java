package org.example.categoryservice.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandlers {

    // not found
    @ExceptionHandler(HttpNotFoundException.class)
    public ResponseEntity<?> handleNotFoundException(HttpNotFoundException ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }

    // exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception ex) {
        return ResponseEntity.status(500).body(ex.getMessage());
    }

}
