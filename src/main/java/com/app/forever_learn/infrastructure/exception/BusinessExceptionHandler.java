package com.app.forever_learn.infrastructure.exception;

import com.app.forever_learn.domain.exception.BusinessException;
import com.app.forever_learn.domain.exception.DomainErrorCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class BusinessExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Object> handleAuthenticationException(BusinessException ex, WebRequest request) {
        DomainErrorCode errorCode = ex.getErrorCode();

        ErrorResponse error = ErrorResponse.builder()
                .message(ex.getMessage())
                .code(errorCode.getCode())
                .error(errorCode.name())
                .details(ex.getMessage())
                .build();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(error);
    }
}
