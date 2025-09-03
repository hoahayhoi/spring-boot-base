package com.app.forever_learn.domain.usecase;

import com.app.forever_learn.domain.dto.authentication.AuthenticationResponse;
import com.app.forever_learn.domain.dto.authentication.LoginRequest;
import com.app.forever_learn.domain.dto.authentication.RefreshTokenRequest;
import com.app.forever_learn.domain.dto.authentication.RegisterRequest;

public interface AuthenticationUseCase {

    AuthenticationResponse login(LoginRequest loginRequest);

    // AuthenticationResponse register(RegisterRequest registerRequest);
    void register(RegisterRequest registerRequest);

    AuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest);

}
