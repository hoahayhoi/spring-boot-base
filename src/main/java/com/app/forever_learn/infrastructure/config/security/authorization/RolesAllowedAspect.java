package com.app.forever_learn.infrastructure.config.security.authorization;

import java.util.Arrays;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.app.forever_learn.infrastructure.exception.AppException;
import com.app.forever_learn.infrastructure.exception.ErrorCode;

@Aspect
@Component
public class RolesAllowedAspect {
    @Before("@annotation(rolesAllow)")
    public void checkRoles(RolesAllowed rolesAllow) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        Boolean hasRole = Arrays.stream(rolesAllow.value())
                .anyMatch(role -> authentication.getAuthorities().contains(new SimpleGrantedAuthority(role.name())));

        if (Boolean.FALSE.equals(hasRole))
            throw new AppException(ErrorCode.ACCESS_DENIED);
    }
}