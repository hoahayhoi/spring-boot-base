package com.app.forever_learn.application.service;

import com.app.forever_learn.infrastructure.config.security.UserPrincipal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;


@Service
public class CurrentUserService {
    public Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }
    
    public boolean isAuthenticated() {
        Authentication authentication = getAuthentication();
        return authentication != null && authentication.isAuthenticated();
    }


    public Jwt getJwt() {
        Authentication authentication = getAuthentication();
        if (authentication instanceof JwtAuthenticationToken jwtAuthenticationToken) {
            return jwtAuthenticationToken.getToken();
        }
        return null;
    }


    public Long getCurrentUserId() {
        Jwt jwt = getJwt();
        if (jwt != null) {
            try {
                String idClaim = jwt.getClaimAsString("id");
                if (idClaim != null) {
                    return Long.valueOf(idClaim);
                }
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }


    public String getCurrentUsername() {
        Authentication authentication = getAuthentication();
        if (authentication != null) {
            return authentication.getName();
        }
        return null;
    }


    public UserPrincipal getCurrentUserPrincipal() {
        Authentication authentication = getAuthentication();
        if (authentication != null &&
                authentication.getPrincipal() instanceof UserPrincipal userPrincipal) {
            return userPrincipal;
        }
        return null;
    }


    public boolean hasAuthority(String authority) {
        Authentication authentication = getAuthentication();
        if (authentication != null) {
            return authentication
                    .getAuthorities()
                    .stream()
                    .anyMatch(
                            grantedAuthority ->
                                    grantedAuthority.getAuthority().equals(authority));
        }
        return false;
    }
}
