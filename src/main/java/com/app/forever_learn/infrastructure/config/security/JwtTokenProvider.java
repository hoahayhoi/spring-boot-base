package com.app.forever_learn.infrastructure.config.security;

import com.app.forever_learn.infrastructure.properties.JwtProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtTokenProvider {

    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;
    private final JwtProperties jwtProperties;

    public static final String CLAIM_ID = "id";
    public static final String CLAIM_AUTHORITIES = "authorities";

    public String generateAccessToken(Authentication authentication) {
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

        Instant now = Instant.now();
        Instant expiryTime = now.plus(jwtProperties.getExpiration(), ChronoUnit.MINUTES);
        List<String> authorities = userPrincipal
                .getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(jwtProperties.getIssuer())
                .issuedAt(now)
                .expiresAt(expiryTime)
                .subject(userPrincipal.getUsername())
                .claim(CLAIM_ID, userPrincipal.getId().toString())
                .claim(CLAIM_AUTHORITIES, authorities)
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }

    public String generateRefreshToken(Long userId) {
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(jwtProperties.getIssuer())
                .issuedAt(Instant.now())
                .expiresAt(getTimeExpire())
                .subject(userId.toString())
                .claim("token_type", "refresh")
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }

    public long getAccessTokenExpirationInMillis() {
        return jwtProperties.getExpiration() * 60 * 1000;
    }

    public Instant getTimeExpire() {
        return Instant.now().plus(jwtProperties.getRefreshTokenExpiration(), ChronoUnit.DAYS);
    }

    public Jwt decodeToken(String token) {
        return jwtDecoder.decode(token);
    }
}