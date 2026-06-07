package btvn.it211_ss20_ex5.service;

import btvn.it211_ss20_ex5.dto.*;
import btvn.it211_ss20_ex5.entity.*;
import btvn.it211_ss20_ex5.repository.*;
import btvn.it211_ss20_ex5.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final FanAccountRepository fanAccountRepository;
    private final AuthSessionRepository authSessionRepository;
    private final JwtService jwtService;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        FanAccount fan = fanAccountRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Fan not found"));

        String accessToken = jwtService.generateAccessToken(fan);
        String refreshToken = jwtService.generateRefreshToken(fan);

        AuthSession session = AuthSession.builder()
                .accessTokenValue(accessToken)
                .refreshTokenValue(refreshToken)
                .isRevoked(false)
                .isExpired(false)
                .fan(fan)
                .build();

        authSessionRepository.save(session);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public AuthResponse refresh(RefreshTokenRequest request) {
        AuthSession session = authSessionRepository
                .findByRefreshTokenValueAndIsRevokedFalseAndIsExpiredFalse(request.getRefreshToken())
                .orElseThrow(() -> new RuntimeException("Refresh token invalid"));

        String email = jwtService.extractUsername(request.getRefreshToken());

        FanAccount fan = fanAccountRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Fan not found"));

        String newAccessToken = jwtService.generateAccessToken(fan);

        session.setAccessTokenValue(newAccessToken);
        authSessionRepository.save(session);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(session.getRefreshTokenValue())
                .build();
    }

    public void logout(String accessToken) {
        String email = jwtService.extractUsername(accessToken);

        FanAccount fan = fanAccountRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Fan not found"));

        authSessionRepository.findAllByFanAndIsRevokedFalseAndIsExpiredFalse(fan)
                .stream()
                .peek(session -> {
                    session.setIsRevoked(true);
                    session.setIsExpired(true);
                })
                .forEach(authSessionRepository::save);

        SecurityContextHolder.clearContext();
    }
}