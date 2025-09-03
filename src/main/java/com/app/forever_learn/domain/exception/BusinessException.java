package com.app.forever_learn.domain.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private final DomainErrorCode errorCode;

    public BusinessException(DomainErrorCode errorCode) {
        super(errorCode.getDefaultMessage());
        this.errorCode = errorCode;
    }

    public BusinessException(DomainErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
}