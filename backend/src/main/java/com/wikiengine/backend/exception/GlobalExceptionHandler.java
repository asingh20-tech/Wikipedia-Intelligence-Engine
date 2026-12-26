package com.wikiengine.backend.exception;


import assignment3.exception.ArticleNotFoundException;
import com.wikiengine.backend.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);


    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidRequest(InvalidRequestException ex, HttpServletRequest request) {

        ErrorResponseDTO responseDTO = new ErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), "Bad Request", ex.getMessage(), request.getRequestURI(), Instant.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
    }

    @ExceptionHandler(ArticleNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleArticleNotFound(ArticleNotFoundException ex, HttpServletRequest request) {

        ErrorResponseDTO responseDTO = new ErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), "Article Not Found", ex.getMessage(), request.getRequestURI(), Instant.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponseDTO> handleMissingParameter(MissingServletRequestParameterException ex, HttpServletRequest request) {

        ErrorResponseDTO responseDTO = new ErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), "Bad Request", "Missing required parameter: " + ex.getParameterName(), request.getRequestURI(), Instant.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponseDTO> handleUnexpectedException(RuntimeException ex, HttpServletRequest request) {
        if (ex instanceof ErrorResponse) {
            throw ex;
        }
        ErrorResponseDTO responseDTO = new ErrorResponseDTO(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Internal Server Error", "An unexpected error occurred.", request.getRequestURI(), Instant.now());
        logger.error("Unexpected server error at {}", request.getRequestURI(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseDTO);
    }


}
