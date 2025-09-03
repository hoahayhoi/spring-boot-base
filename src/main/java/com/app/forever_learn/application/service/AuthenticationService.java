package com.app.forever_learn.application.service;

import com.app.forever_learn.domain.dto.authentication.AuthenticationResponse;
import com.app.forever_learn.domain.dto.authentication.LoginRequest;
import com.app.forever_learn.domain.dto.authentication.RefreshTokenRequest;
import com.app.forever_learn.domain.dto.authentication.RegisterRequest;
import com.app.forever_learn.domain.enums.RoleType;
import com.app.forever_learn.domain.exception.BusinessException;
import com.app.forever_learn.domain.exception.DomainErrorCode;
import com.app.forever_learn.domain.model.auth.Role;
import com.app.forever_learn.domain.model.auth.User;
import com.app.forever_learn.domain.model.auth.UserToken;
import com.app.forever_learn.domain.repository.UserRepository;
import com.app.forever_learn.domain.repository.UserTokenRepository;
import com.app.forever_learn.domain.usecase.AuthenticationUseCase;
import com.app.forever_learn.infrastructure.config.security.JwtTokenProvider;
import com.app.forever_learn.infrastructure.config.security.UserPrincipal;
import com.app.forever_learn.infrastructure.exception.AppException;
import com.app.forever_learn.infrastructure.exception.ErrorCode;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthenticationService implements AuthenticationUseCase {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final PasswordEncoder passwordEncoder;
    private final UserTokenRepository userTokenRepository;
    private final UserDetailsService userDetailsService;

    @Override
    public AuthenticationResponse login(LoginRequest loginRequest) {
        try {
            
            // Xác thực username/password
            var usernamePassword = new UsernamePasswordAuthenticationToken(
                    loginRequest.getUsername(),
                    loginRequest.getPassword());

                    Authentication authentication = authenticationManager
                    .authenticate(usernamePassword);

            SecurityContextHolder.getContext().setAuthentication(authentication);

            System.out.println("1111");

            // Lấy thông tin người dùng
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

            // Tạo tokens
            String accessToken = tokenProvider.generateAccessToken(authentication);
            String refreshToken = tokenProvider.generateRefreshToken(userPrincipal.getId());

            // Save token to database
            createUserToken(accessToken, refreshToken, userPrincipal.getId());

            // Tạo response
            return AuthenticationResponse.builder()
                    .accessToken(accessToken)
                    .refreshToken(refreshToken)
                    .tokenType("Bearer")
                    .expiresIn(tokenProvider.getAccessTokenExpirationInMillis())
                    .roles(userPrincipal.getRoles())
                    .userId(userPrincipal.getId())
                    .build();
        } catch (BadCredentialsException e) {
            throw new AppException(ErrorCode.INVALID_CREDENTIALS);
        }

    }

    @Override
    @Transactional
    // public AuthenticationResponse register(RegisterRequest registerRequest) {
    public void register(RegisterRequest registerRequest) {
        // Validate request data
        validateRegistrationRequest(registerRequest);

        // Create new user entity
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setPhone(registerRequest.getPhone());
        user.setRoles(List.of(new Role(RoleType.STUDENT)));

        // Save to database
        userRepository.save(user);
    }

    @Override
    @Transactional
    public AuthenticationResponse refreshToken(RefreshTokenRequest refreshTokenRequest) {
        Boolean tokenIsExpired = false;
        UserToken userToken = userTokenRepository.findByRefreshToken(refreshTokenRequest.getRefreshToken());
        if (userToken == null || userToken.getIsReset())
            throw new AppException(ErrorCode.ACCESS_DENIED);

        if (userToken.getRefreshTokenExpire().isBefore(LocalDateTime.now(ZoneId.systemDefault())))
            throw new AppException(ErrorCode.TOKEN_EXPIRED);

        try {
            tokenProvider.decodeToken(userToken.getAccessToken());
        } catch (JwtException e) {
            tokenIsExpired = true;
        }

        if (Boolean.FALSE.equals(tokenIsExpired))
            throw new AppException(ErrorCode.ACCESS_DENIED);

        User user = userRepository.findById(userToken.getUserId()).orElseThrow();
        UserDetails userDetail = userDetailsService.loadUserByUsername(user.getEmail());
        var authentication = new UsernamePasswordAuthenticationToken(
                userDetail, null,
                userDetail.getAuthorities());

        String accessToken = tokenProvider.generateAccessToken(authentication);
        String refreshToken = tokenProvider.generateRefreshToken(user.getId());

        // Save token to database
        createUserToken(accessToken, refreshToken, user.getId());

        // Update isReset
        userToken.setIsReset(true);
        userTokenRepository.save(userToken);

        // Tạo response
        return AuthenticationResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(tokenProvider.getAccessTokenExpirationInMillis())
                .build();
    }

    /**
     * Validates that username and email are unique
     */
    private void validateRegistrationRequest(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException(DomainErrorCode.USERNAME_ALREADY_EXISTS);
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(DomainErrorCode.EMAIL_ALREADY_EXISTS);
        }

        if (Objects.nonNull(request.getPhone()) && userRepository.existsByPhone(request.getPhone())) {
            throw new BusinessException(DomainErrorCode.PHONE_ALREADY_EXISTS);
        }
    }

    private void createUserToken(String accessToken, String refreshToken, Long userId) {
        UserToken userToken = UserToken.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userId(userId)
                .refreshTokenExpire(LocalDateTime.ofInstant(tokenProvider.getTimeExpire(), ZoneId.systemDefault()))
                .build();
        userTokenRepository.save(userToken);
    }
}
