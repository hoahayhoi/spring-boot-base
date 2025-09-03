package com.app.forever_learn.domain.model.auth;

import jakarta.persistence.*;
import lombok.*;
import lombok.Builder.Default;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@Table(name = "user_token")
@AllArgsConstructor
@NoArgsConstructor
public class UserToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "access_token")
    private String accessToken;

    @Column(name = "refresh_token")
    private String refreshToken;

    @Column(name = "refresh_token_expire")
    private LocalDateTime refreshTokenExpire;

    @Column(name = "is_reset")
    @Default
    private Boolean isReset = false;

    @Column(name = "created_at")
    @Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
