package com.app.forever_learn.presentation.rest.dto.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

public class ResponseEntityData<T> extends ResponseEntity<ResponseData<T>> {
    public ResponseEntityData(HttpStatusCode status) {
        super(status);
    }

    public ResponseEntityData(ResponseData<T> body, HttpStatusCode status) {
        super(body, status);
    }

    public static <T> ResponseEntityData<T> success(T body) {
        var responseData = ResponseData
                .<T>builder()
                .status(true)
                .data(body)
                .message("")
                .build();

        return new ResponseEntityData<>(responseData, HttpStatus.OK);
    }


}
