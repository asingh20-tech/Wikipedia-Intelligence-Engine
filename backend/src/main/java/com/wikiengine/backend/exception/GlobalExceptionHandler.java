package com.wikiengine.backend.exception;


import com.wikiengine.backend.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidRequest(InvalidRequestException ex, HttpServletRequest request) {

        ErrorResponseDTO responseDTO = new ErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), "OOP S it is a BAD REQUEST ", ex.getMessage(), request.getRequestURI(), Instant.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
    }
}
