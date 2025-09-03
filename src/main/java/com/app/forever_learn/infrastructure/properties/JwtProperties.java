package com.app.forever_learn.infrastructure.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "jwt")
@Component
@Validated
@Getter
@Setter
public class JwtProperties {
    private long expiration;
    private String issuer;
    private long refreshTokenExpiration;
}