package com.example.util;

public final class StringUtil {
    private StringUtil() {}

    public static String safeTrim(String input) {
        return input == null ? "" : input.trim();
    }
}
