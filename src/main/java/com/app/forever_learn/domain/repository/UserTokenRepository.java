package com.app.forever_learn.domain.repository;

import com.app.forever_learn.domain.model.auth.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserTokenRepository extends JpaRepository<UserToken, Long> {
    UserToken findByRefreshToken(String refreshToken);
}
