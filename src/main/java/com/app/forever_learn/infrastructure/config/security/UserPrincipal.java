package com.app.forever_learn.infrastructure.config.security;

import com.app.forever_learn.domain.enums.RoleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserPrincipal implements UserDetails {
    private Long id;
    private String username;
    private String password;
    private Collection<? extends GrantedAuthority> authorities;

    public List<RoleType> getRoles() {
        return authorities.stream().map(grantedAuthority -> RoleType.valueOf(grantedAuthority.getAuthority())).toList();
    }
}
