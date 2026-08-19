package com.hareshkumar.sunrisedental.backend.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank @Size(max = 160) String identifier,
        @NotBlank @Size(max = 100) String password) {
}
