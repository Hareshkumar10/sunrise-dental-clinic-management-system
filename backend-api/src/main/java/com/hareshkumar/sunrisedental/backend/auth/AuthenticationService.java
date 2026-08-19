package com.hareshkumar.sunrisedental.backend.auth;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Base64;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthenticationService {
    static final int MAX_FAILURES = 5;
    private static final int LOCK_MINUTES = 15;
    private static final int SESSION_HOURS = 8;
    private final AuthenticationRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final SecureRandom secureRandom;
    private final Clock clock;

    public AuthenticationService(AuthenticationRepository repository, PasswordEncoder passwordEncoder) {
        this(repository, passwordEncoder, new SecureRandom(), Clock.systemDefaultZone());
    }

    AuthenticationService(AuthenticationRepository repository, PasswordEncoder passwordEncoder,
                          SecureRandom secureRandom, Clock clock) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.secureRandom = secureRandom;
        this.clock = clock;
    }

    @Transactional
    public LoginResponse login(LoginRequest request, String ip, String agent) {
        String identifier = request.identifier().trim();
        UserLoginRecord user = repository.findByIdentifier(identifier).orElse(null);
        if (user == null) {
            repository.recordUnknownFailure(identifier, ip, agent);
            throw invalidCredentials();
        }
        LocalDateTime now = LocalDateTime.now(clock);
        boolean active = user.status().permitsLogin();
        boolean expiredLock = user.status() == com.hareshkumar.sunrisedental.domain.AccountStatus.LOCKED
                && (user.lockedUntil() == null || !user.lockedUntil().isAfter(now));
        if ((!active && !expiredLock) || (user.lockedUntil() != null && user.lockedUntil().isAfter(now))) {
            throw new AuthenticationException(HttpStatus.LOCKED,
                    "This account is not available. Contact an administrator.");
        }
        if (!passwordEncoder.matches(request.password(), user.passwordHash())) {
            int attempts = user.failedAttempts() + 1;
            LocalDateTime lockUntil = attempts >= MAX_FAILURES ? now.plusMinutes(LOCK_MINUTES) : null;
            repository.recordFailure(user, identifier, ip, agent, attempts, lockUntil);
            throw invalidCredentials();
        }
        byte[] tokenBytes = new byte[32];
        secureRandom.nextBytes(tokenBytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
        LocalDateTime expiresAt = now.plusHours(SESSION_HOURS);
        repository.recordSuccess(user, identifier, ip, agent, sha256(token), expiresAt);
        return new LoginResponse(user.userId(), user.fullName(), user.role(), token, expiresAt);
    }

    private AuthenticationException invalidCredentials() {
        return new AuthenticationException(HttpStatus.UNAUTHORIZED, "Invalid username, email, phone number or password.");
    }

    private byte[] sha256(String value) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 is unavailable", exception);
        }
    }
}
