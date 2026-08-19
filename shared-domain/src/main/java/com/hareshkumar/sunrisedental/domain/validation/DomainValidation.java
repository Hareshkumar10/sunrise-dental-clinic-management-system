package com.hareshkumar.sunrisedental.domain.validation;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public final class DomainValidation {
    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private static final Pattern PHONE = Pattern.compile("^[+]?[0-9][0-9 ()-]{5,18}[0-9]$");

    private DomainValidation() {
    }

    public static String required(String value, String field, int maximumLength) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        String clean = value.trim();
        if (clean.length() > maximumLength) {
            throw new IllegalArgumentException(field + " must not exceed " + maximumLength + " characters");
        }
        return clean;
    }

    public static String optional(String value, String field, int maximumLength) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return required(value, field, maximumLength);
    }

    public static String email(String value) {
        String clean = optional(value, "Email", 160);
        if (clean != null && !EMAIL.matcher(clean).matches()) {
            throw new IllegalArgumentException("Email address is invalid");
        }
        return clean;
    }

    public static String phone(String value, String field, boolean required) {
        String clean = required ? required(value, field, 20) : optional(value, field, 20);
        if (clean != null && !PHONE.matcher(clean).matches()) {
            throw new IllegalArgumentException(field + " is invalid");
        }
        return clean;
    }

    public static BigDecimal money(BigDecimal value, String field) {
        if (value == null || value.signum() < 0) {
            throw new IllegalArgumentException(field + " must be zero or greater");
        }
        return value.setScale(2, java.math.RoundingMode.HALF_UP);
    }
}
