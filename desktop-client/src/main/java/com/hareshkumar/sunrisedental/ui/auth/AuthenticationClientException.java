package com.hareshkumar.sunrisedental.ui.auth;

public final class AuthenticationClientException extends RuntimeException {
    public AuthenticationClientException(String message) {
        super(message);
    }

    public AuthenticationClientException(String message, Throwable cause) {
        super(message, cause);
    }
}
