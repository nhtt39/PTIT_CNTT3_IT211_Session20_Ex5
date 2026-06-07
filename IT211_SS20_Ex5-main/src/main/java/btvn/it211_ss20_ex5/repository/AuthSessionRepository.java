package btvn.it211_ss20_ex5.repository;

import btvn.it211_ss20_ex5.entity.AuthSession;
import btvn.it211_ss20_ex5.entity.FanAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AuthSessionRepository extends JpaRepository<AuthSession, Long> {

    Optional<AuthSession> findByRefreshTokenValueAndIsRevokedFalseAndIsExpiredFalse(
            String refreshTokenValue
    );

    Optional<AuthSession> findByAccessTokenValueAndIsRevokedFalseAndIsExpiredFalse(
            String accessTokenValue
    );

    List<AuthSession> findAllByFanAndIsRevokedFalseAndIsExpiredFalse(FanAccount fan);
}