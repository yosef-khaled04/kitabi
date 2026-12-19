package com.bya.kitabi.utils.authUtils;

import android.util.Patterns;

public class ValidationUtils {

    public static boolean isValidEmail(String email) {
        return email != null &&
                Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public static boolean isValidPassword(String password) {
        return password != null &&
                password.length() >= 6;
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