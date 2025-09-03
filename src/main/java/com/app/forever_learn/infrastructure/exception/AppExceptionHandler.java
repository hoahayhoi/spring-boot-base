package com.app.forever_learn.infrastructure.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class AppExceptionHandler {

    @ExceptionHandler(AppException.class)
    public ResponseEntity<Object> handleAppException(AppException ex) {
        log.error("App error: {}", ex.getMessage(), ex);
        
        ErrorResponse error = ErrorResponse.builder()
                .message(ex.getMessage())
                .code(ex.getErrorCode().getCode())
                .error(ex.getErrorCode().name())
                .build();

        return ResponseEntity
                .status(ex.getErrorCode().getHttpStatus())
                .body(error);
    }
}