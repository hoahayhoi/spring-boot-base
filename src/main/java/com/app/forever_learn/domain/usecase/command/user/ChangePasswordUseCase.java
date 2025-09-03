package com.app.forever_learn.domain.usecase.command.user;

import com.app.forever_learn.domain.command.user.ChangePasswordCommand;
import com.app.forever_learn.domain.shared.command.CommandHandler;

public interface ChangePasswordUseCase extends CommandHandler<ChangePasswordCommand, Void> {
}