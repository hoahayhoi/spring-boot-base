package com.app.forever_learn.presentation.doc;


import com.app.forever_learn.domain.dto.authentication.AuthenticationResponse;
import com.app.forever_learn.domain.dto.authentication.LoginRequest;
import com.app.forever_learn.domain.dto.authentication.RefreshTokenRequest;
import com.app.forever_learn.domain.dto.authentication.RegisterRequest;
import com.app.forever_learn.infrastructure.exception.ErrorResponse;
import com.app.forever_learn.presentation.rest.dto.response.ResponseEntityData;
import com.app.forever_learn.presentation.rest.dto.test.TestRequest;
import com.app.forever_learn.presentation.rest.dto.user.UpdateUserPasswordRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/auth")
@Tag(
        name = "Authentication",
        description = "Authentication API for login, registration and token refresh operations"
)
public interface AuthControllerDoc {

    @Operation(
            summary = "User login",
            description = "Authenticates a user using a username or email and password, and returns a JWT token pair (access token and refresh token)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully authenticated and tokens returned."),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid login credentials.",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized login attempt.",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping("/login")
    ResponseEntityData<AuthenticationResponse> login(@Valid @RequestBody LoginRequest loginRequest);

    @Operation(
            summary = "User registration",
            description = "Registers a new user account with the provided details and returns authentication tokens upon successful registration."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User successfully registered."),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid registration data.",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized registration attempt.",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping("/register")
    ResponseEntityData<Boolean> register(@RequestBody RegisterRequest registerRequest);

    @Operation(
            summary = "Refresh authentication token",
            description = "Refreshes the user's access token using a valid refresh token and returns a new token pair."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Token refreshed successfully."),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid refresh token.",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Expired or invalid refresh token.",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping("/refresh_token")
    ResponseEntityData<AuthenticationResponse> refreshToken(@RequestBody RefreshTokenRequest refreshTokenRequest);

    @Operation(summary = "Change current user password", description = "Change current user password")
    @PatchMapping("/change-password-current-user")
    ResponseEntityData<Boolean> changePasswordCurrentUser(@RequestBody UpdateUserPasswordRequest request);

    @Operation(summary = "Test RBAC", description = "Test RBAC")
    @PostMapping("/test")
    ResponseEntityData<Boolean> test(@RequestBody TestRequest request);
}