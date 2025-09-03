package com.app.forever_learn.domain.shared.command;

public interface CommandBus {
    <C, R> R dispatch(C command);
}
