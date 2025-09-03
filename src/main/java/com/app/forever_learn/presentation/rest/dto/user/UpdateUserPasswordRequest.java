package com.app.forever_learn.presentation.rest.dto.user;

import lombok.Data;

@Data
public class UpdateUserPasswordRequest {
    private String currentPassword;
    private String newPassword;
}
