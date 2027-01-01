package com.bya.kitabi.utils.authUtils;

import java.util.regex.Pattern;

public class ValidationUtils {

    public static boolean isValidEmail(String email) {
        return email != null &&
                Pattern.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
                        email
                );
    }

    public static boolean isValidPassword(String password) {
        return password != null &&
                password.length() >= 8;
    }

    public static boolean isValidPhone(String phone) {

        if (phone == null) {
            return false;
        }

        String cleanPhone = phone.replaceAll("[\\s()-]", "");

        return cleanPhone.matches("^\\+?[0-9]{7,15}$");
    }

    public static boolean isValidName(String name) {
        return name != null &&
                !name.trim().isEmpty();
    }
}