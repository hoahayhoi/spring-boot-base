package com.app.forever_learn.domain.usecase.command.user;

import com.app.forever_learn.domain.command.admin.AdminUpdatePasswordCommand;
import com.app.forever_learn.domain.shared.command.CommandHandler;

public interface AdminUpdatePasswordUseCase extends CommandHandler<AdminUpdatePasswordCommand, Void> {
}