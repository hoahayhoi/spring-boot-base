package com.app.forever_learn.infrastructure.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class AuthenticationHandler {

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Object> handleAuthenticationException(AuthenticationException ex, WebRequest request) {
        ErrorCode errorCode = ErrorCode.UNAUTHORIZED;

        if (ex.getCause() instanceof JwtException) {
            errorCode = ex.getMessage().contains("Invalid signature") ? ErrorCode.INVALID_TOKEN
                    : ErrorCode.TOKEN_EXPIRED;
        }

        ErrorResponse error = ErrorResponse.builder()
                .message(ex.getMessage())
                .code(errorCode.getCode())
                .error(errorCode.name())
                .details(ex.getMessage())
                .build();

        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(error);
    }
}
