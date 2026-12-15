package com.poketeams.backend.exception;

import com.poketeams.backend.dto.response.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleStatus(ResponseStatusException ex) {
        HttpStatus status = HttpStatus.valueOf(ex.getStatusCode().value());
        return ResponseEntity.status(status)
                .body(new ErrorResponse(
                        status.value(),
                        status.getReasonPhrase(),
                        ex.getReason(),
                        LocalDateTime.now()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return ResponseEntity.badRequest()
                .body(new ErrorResponse(400, "Bad Request", msg, LocalDateTime.now()));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentials() {

        HttpStatus status = HttpStatus.UNAUTHORIZED;
        return ResponseEntity.status(status)
                .body(new ErrorResponse(
                        status.value(),
                        "Unauthorized",
                        "Invalid username or password",
                        LocalDateTime.now()));
    }


    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    public  ResponseEntity<ErrorResponse> handleNotFound() {
        HttpStatus status = HttpStatus.NOT_FOUND ;
        return ResponseEntity.status(status)
                .body(new ErrorResponse(
                        status.value(),
                        "Not Found",
                        "Pokemon not found",
                        LocalDateTime.now()));
    }

    @ExceptionHandler(RestClientException.class)
    public ResponseEntity<ErrorResponse> handleRestClientException(RestClientException ex) {
        log.error("PokéAPI error", ex);

        HttpStatus status = HttpStatus.BAD_GATEWAY ;
        return ResponseEntity.status(status)
                .body(new ErrorResponse(
                        status.value(),
                        "Bad Gateway",
                        "Error communicating with PokéAPI",
                        LocalDateTime.now()));
    }
}
