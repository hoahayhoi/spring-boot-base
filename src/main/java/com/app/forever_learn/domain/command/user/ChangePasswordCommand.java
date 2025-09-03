package com.app.forever_learn.domain.command.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ChangePasswordCommand {
    private Long userId;
    private String currentPassword;
    private String newPassword;
    //private boolean isCurrentUser;
}