package com.rev.passwordmanager;

import java.util.regex.Pattern;

public final class ValidationUtil {

    private ValidationUtil() {}

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");


    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static void requireNotBlank(String value, String field) {
        if (isBlank(value)) {
            throw new IllegalArgumentException(field + " cannot be empty or null");
        }
    }

    public static void requireMaxLen(String value, String field, int max) {
        if (value != null && value.length() > max) {
            throw new IllegalArgumentException(field + " cannot exceed " + max + " characters");
        }
    }

    public static void requireValidEmail(String email) {
        requireNotBlank(email, "Email");
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    public static void requireValidPassword(String pwd) {
        requireNotBlank(pwd, "Password");

        boolean strong =
                pwd.length() >= 8 &&
                        pwd.matches(".[A-Z].") &&
                        pwd.matches(".[a-z].") &&
                        pwd.matches(".\\d.");

        if (!strong) {
            throw new IllegalArgumentException(
                    "Password must be 8+ chars with uppercase, lowercase, and number"
            );
        }
    }
}