package com.app.forever_learn.presentation.rest.dto.test;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TestRequest {
    @NotEmpty(message = "Không được để trống field này")
    private String test;

    @NotNull
    private BigDecimal price;
}
