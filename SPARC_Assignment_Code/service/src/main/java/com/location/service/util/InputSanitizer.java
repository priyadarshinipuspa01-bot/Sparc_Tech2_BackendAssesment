package com.location.service.util;


public final class InputSanitizer {

    private InputSanitizer() {
        // prevent instantiation
    }

    public static String sanitize(String value) {
        return value == null ? null : value.trim();
    }
}
