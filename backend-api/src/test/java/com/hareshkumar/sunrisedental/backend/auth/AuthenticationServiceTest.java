package com.hareshkumar.sunrisedental.backend.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.hareshkumar.sunrisedental.domain.AccountStatus;
import com.hareshkumar.sunrisedental.domain.RoleCode;
import java.security.SecureRandom;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;

class AuthenticationServiceTest {
    private AuthenticationRepository repository;
    private PasswordEncoder encoder;
    private AuthenticationService service;

    @BeforeEach
    void setUp() {
        repository = mock(AuthenticationRepository.class);
        encoder = mock(PasswordEncoder.class);
        SecureRandom random = mock(SecureRandom.class);
        service = new AuthenticationService(repository, encoder, random,
                Clock.fixed(Instant.parse("2026-08-19T05:30:00Z"), ZoneOffset.UTC));
    }

    @Test
    void successfulLoginReturnsDatabaseRoleAndCreatesSession() {
        UserLoginRecord user = activeUser(0);
        when(repository.findByIdentifier("hareshkumar")).thenReturn(Optional.of(user));
        when(encoder.matches("Correct#123", user.passwordHash())).thenReturn(true);

        LoginResponse response = service.login(new LoginRequest("hareshkumar", "Correct#123"),
                "127.0.0.1", "test-client");

        assertEquals(RoleCode.ADMIN, response.role());
        assertEquals("Hareshkumar", response.displayName());
        assertFalse(response.accessToken().isBlank());
        verify(repository).recordSuccess(eq(user), eq("hareshkumar"), eq("127.0.0.1"),
                eq("test-client"), any(byte[].class), any(LocalDateTime.class));
    }

    @Test
    void fifthInvalidPasswordLocksAccount() {
        UserLoginRecord user = activeUser(4);
        when(repository.findByIdentifier("hareshkumar")).thenReturn(Optional.of(user));
        when(encoder.matches(anyString(), anyString())).thenReturn(false);

        AuthenticationException error = assertThrows(AuthenticationException.class,
                () -> service.login(new LoginRequest("hareshkumar", "wrong"), "127.0.0.1", "test"));

        assertEquals(HttpStatus.UNAUTHORIZED, error.status());
        verify(repository).recordFailure(eq(user), eq("hareshkumar"), eq("127.0.0.1"),
                eq("test"), eq(5), any(LocalDateTime.class));
    }

    @Test
    void suspendedAccountCannotAuthenticate() {
        UserLoginRecord user = new UserLoginRecord(1, "hareshkumar", "$2a$12$hash", "Hareshkumar",
                RoleCode.ADMIN, AccountStatus.SUSPENDED, 0, null);
        when(repository.findByIdentifier("hareshkumar")).thenReturn(Optional.of(user));

        AuthenticationException error = assertThrows(AuthenticationException.class,
                () -> service.login(new LoginRequest("hareshkumar", "password"), "127.0.0.1", "test"));

        assertEquals(HttpStatus.LOCKED, error.status());
        verify(encoder, never()).matches(anyString(), anyString());
    }

    private UserLoginRecord activeUser(int failedAttempts) {
        return new UserLoginRecord(1, "hareshkumar", "$2a$12$hash", "Hareshkumar",
                RoleCode.ADMIN, AccountStatus.ACTIVE, failedAttempts, null);
    }
}
