package com.telco.smsplatform.exception;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle @Valid errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult().getAllErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .findFirst()
                .orElse("Invalid request");

        return new ResponseEntity<>(
                "STATUS: REJECTED~~RESPONSE_CODE: FAILURE~~" + errorMessage,
                HttpStatus.BAD_REQUEST
        );
    }

    //JWT Token expired
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<String> handleExpiredJwtException(ExpiredJwtException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("JWT token expired, please login again");
    }

    //invalid JWT token
    @ExceptionHandler({MalformedJwtException.class, SignatureException.class,
            UnsupportedJwtException.class, IllegalArgumentException.class})
    public ResponseEntity<String> handleInvalidJwtException(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid JWT token");
    }

    //JWT authentication failed (bad credentials)
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<String> handleBadCredentialsException(AuthenticationException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("JWT authentication failed, invalid username or password");
    }

    // Handle generic exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericExceptions(Exception ex) {
        return new ResponseEntity<>(
                "STATUS: REJECTED~~RESPONSE_CODE: FAILURE~~" + ex.getMessage(),
                HttpStatus.BAD_REQUEST
        );
    }
}

