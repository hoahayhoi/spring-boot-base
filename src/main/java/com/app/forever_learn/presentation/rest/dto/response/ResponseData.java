package com.app.forever_learn.presentation.rest.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseData<T> {
    private Boolean status;
    private T data;
    private String message;
}
