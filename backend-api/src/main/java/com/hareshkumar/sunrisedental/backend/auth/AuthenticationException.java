package com.hareshkumar.sunrisedental.backend.auth;

import org.springframework.http.HttpStatus;

public final class AuthenticationException extends RuntimeException {
    private final HttpStatus status;

    public AuthenticationException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus status() {
        return status;
    }
}
