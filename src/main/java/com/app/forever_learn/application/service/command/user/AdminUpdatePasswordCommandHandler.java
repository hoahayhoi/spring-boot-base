package com.app.forever_learn.application.service.command.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import com.app.forever_learn.domain.command.admin.AdminUpdatePasswordCommand;
import com.app.forever_learn.domain.model.auth.User;
import com.app.forever_learn.domain.repository.UserRepository;
import com.app.forever_learn.domain.shared.command.CommandHandlerFor;
import com.app.forever_learn.domain.usecase.command.user.AdminUpdatePasswordUseCase;
import com.app.forever_learn.infrastructure.exception.AppException;
import com.app.forever_learn.infrastructure.exception.ErrorCode;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@CommandHandlerFor(AdminUpdatePasswordCommand.class)
public class AdminUpdatePasswordCommandHandler implements AdminUpdatePasswordUseCase {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public Void handle(AdminUpdatePasswordCommand command) {
        User user = userRepository.findById(command.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        user.setPassword(passwordEncoder.encode(command.getNewPassword()));
        userRepository.save(user);
        return null;
    }
}