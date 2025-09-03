package com.app.forever_learn.application.service.command.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import com.app.forever_learn.application.service.CurrentUserService;
import com.app.forever_learn.domain.command.user.ChangePasswordCommand;
import com.app.forever_learn.domain.model.auth.User;
import com.app.forever_learn.domain.repository.UserRepository;
import com.app.forever_learn.domain.shared.command.CommandHandlerFor;
import com.app.forever_learn.domain.usecase.command.user.ChangePasswordUseCase;
import com.app.forever_learn.infrastructure.exception.AppException;
import com.app.forever_learn.infrastructure.exception.ErrorCode;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@CommandHandlerFor(ChangePasswordCommand.class)
public class ChangePasswordCommandHandler implements ChangePasswordUseCase {
    private final UserRepository userRepository;
    private final CurrentUserService currentUserService;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public Void handle(ChangePasswordCommand command) {
        User user = userRepository.findById(currentUserService.getCurrentUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        if (!passwordEncoder.matches(command.getCurrentPassword(), user.getPassword())) {
            throw new AppException(ErrorCode.INVALID_PASSWORD);
        }

        user.setPassword(passwordEncoder.encode(command.getNewPassword()));
        userRepository.save(user);
        
        return null;
    }
}