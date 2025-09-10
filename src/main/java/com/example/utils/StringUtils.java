package com.example.utils;

public class StringUtils {

    public boolean isPalindrome(String input) {
        if (input == null) return false;
        String normalized = input.replaceAll("\\s+", "").toLowerCase();
        String reversed = reverse(normalized);
        return normalized.equals(reversed);
    }

    public String reverse(String input) {
        if (input == null) return null;
        return new StringBuilder(input).reverse().toString();
    }

    public boolean isBlank(String input) {
        return input == null || input.trim().isEmpty();
    }
}
