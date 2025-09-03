package com.app.forever_learn.infrastructure.config.security;

import lombok.AllArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class JwtAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

        @Override
        public AbstractAuthenticationToken convert(@SuppressWarnings("null") Jwt jwt) {

                @SuppressWarnings("unchecked")
                Collection<GrantedAuthority> authorities = ((List<String>) jwt.getClaim("authorities"))
                                .stream()
                                .map(SimpleGrantedAuthority::new)
                                .collect(Collectors.toList());

                UserPrincipal userPrincipal = UserPrincipal.builder()
                                .username(jwt.getSubject())
                                .id(Long.valueOf(jwt.getClaimAsString("id")))
                                .authorities(authorities)
                                .build();

                return new JwtAuthenticationToken(
                                jwt,
                                userPrincipal.getAuthorities(),
                                userPrincipal.getUsername());
        }
}
