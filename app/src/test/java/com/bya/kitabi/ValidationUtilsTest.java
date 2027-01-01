
package com.bya.kitabi;

import com.bya.kitabi.utils.authUtils.ValidationUtils;

import org.junit.Test;

import static org.junit.Assert.*;

public class ValidationUtilsTest {

    @Test
    public void validName_shouldReturnTrue() {
        assertTrue(ValidationUtils.isValidName("Ahmed"));
    }

    @Test
    public void emptyName_shouldReturnFalse() {
        assertFalse(ValidationUtils.isValidName(""));
    }

    @Test
    public void validEmail_shouldReturnTrue() {
        assertTrue(ValidationUtils.isValidEmail("test@gmail.com"));
    }

    @Test
    public void invalidEmail_shouldReturnFalse() {
        assertFalse(ValidationUtils.isValidEmail("invalidemail"));
        assertFalse(ValidationUtils.isValidEmail("test@"));
        assertFalse(ValidationUtils.isValidEmail("@gmail.com"));
        assertFalse(ValidationUtils.isValidEmail("test@gmail"));
        assertFalse(ValidationUtils.isValidEmail(""));
        assertFalse(ValidationUtils.isValidEmail(null));
    }

    @Test
    public void invalidPassword_shouldReturnFalse() {
        assertFalse(ValidationUtils.isValidPassword("1234567"));
    }

    @Test
    public void validPassword_shouldReturnTrue() {
        assertTrue(ValidationUtils.isValidPassword("12345678"));
    }

    @Test
    public void shortPassword_shouldReturnFalse() {
        assertFalse(ValidationUtils.isValidPassword("12345"));
    }

    @Test
    public void validPhone_shouldReturnTrue() {
        assertTrue(ValidationUtils.isValidPhone("+970599123456"));
    }

    @Test
    public void invalidPhone_shouldReturnFalse() {
        assertFalse(ValidationUtils.isValidPhone("123"));
    }
}
