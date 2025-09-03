package com.app.forever_learn.domain.shared.command;

public interface CommandHandler<C, R> {
    R handle(C command);
}
