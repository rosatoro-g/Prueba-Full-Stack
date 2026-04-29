package com.api.prueba_1.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice

public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String>HandlerError(RuntimeException rte){
        return ResponseEntity.status(404).body(rte.getMessage());
    }
}
