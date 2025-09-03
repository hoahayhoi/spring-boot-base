package com.app.forever_learn.infrastructure.exception;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ErrorResponse {
    private String error;
    private String code;
    private String message;
    private Object details;
}