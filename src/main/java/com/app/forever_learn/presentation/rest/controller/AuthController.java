package com.app.forever_learn.presentation.rest.controller;

import com.app.forever_learn.domain.command.user.ChangePasswordCommand;
import com.app.forever_learn.domain.dto.authentication.AuthenticationResponse;
import com.app.forever_learn.domain.dto.authentication.LoginRequest;
import com.app.forever_learn.domain.dto.authentication.RefreshTokenRequest;
import com.app.forever_learn.domain.dto.authentication.RegisterRequest;
import com.app.forever_learn.domain.enums.RoleType;
import com.app.forever_learn.domain.shared.command.CommandBus;
import com.app.forever_learn.domain.usecase.AuthenticationUseCase;
import com.app.forever_learn.infrastructure.config.security.authorization.RolesAllowed;
import com.app.forever_learn.presentation.doc.AuthControllerDoc;
import com.app.forever_learn.presentation.rest.dto.response.ResponseEntityData;
import com.app.forever_learn.presentation.rest.dto.test.TestRequest;
import com.app.forever_learn.presentation.rest.dto.user.UpdateUserPasswordRequest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController implements AuthControllerDoc {
    private final AuthenticationUseCase authenticationUseCase;
    private final CommandBus commandBus;

    @Override
    public ResponseEntityData<AuthenticationResponse> login(LoginRequest loginRequest) {
        AuthenticationResponse authenticationResponse = authenticationUseCase.login(loginRequest);
        return ResponseEntityData.success(authenticationResponse);
    }

    @Override
    public ResponseEntityData<Boolean> register(RegisterRequest registerRequest) {
        authenticationUseCase.register(registerRequest);
        return ResponseEntityData.success(true);
    }


    @Override
    public ResponseEntityData<AuthenticationResponse> refreshToken(RefreshTokenRequest refreshTokenRequest) {
        AuthenticationResponse authenticationResponse = authenticationUseCase.refreshToken(refreshTokenRequest);
        return ResponseEntityData.success(authenticationResponse);
    }

    @Override
    public ResponseEntityData<Boolean> changePasswordCurrentUser(UpdateUserPasswordRequest request) {
        ChangePasswordCommand command = new ChangePasswordCommand();
        command.setCurrentPassword(request.getCurrentPassword());
        command.setNewPassword(request.getNewPassword());
        commandBus.dispatch(command);
        return ResponseEntityData.success(true);
    }

    @Override
    @RolesAllowed({ RoleType.ADMIN, RoleType.STUDENT })
    public ResponseEntityData<Boolean> test(TestRequest request) {
        return ResponseEntityData.success(true);
    }

}
