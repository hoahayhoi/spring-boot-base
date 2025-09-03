package com.app.forever_learn.domain.command.admin;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AdminUpdatePasswordCommand {
    private Long userId;
    private String newPassword;
}
