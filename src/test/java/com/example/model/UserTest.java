package com.example.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import static org.assertj.core.api.Assertions.*;

@DisplayName("User Entity Tests")
class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setPassword("password123");
        user.setActive(true);
    }

    @Test
    @DisplayName("Should validate correct email")
    void shouldValidateCorrectEmail() {
        // Given
        user.setEmail("valid@example.com");

        // When
        boolean result = user.isValidEmail();

        // Then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("Should reject invalid email")
    void shouldRejectInvalidEmail() {
        // Given
        user.setEmail("invalid-email");

        // When
        boolean result = user.isValidEmail();

        // Then
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("Should reject null email")
    void shouldRejectNullEmail() {
        user.setEmail(null);

        assertThat(user.isValidEmail()).isFalse();
    }

    // Schritt 11 (TDD): erst dieser Test (RED), dann das neue Pattern in User (GREEN)
    @Test
    @DisplayName("Should validate email with subdomains")
    void shouldValidateEmailWithSubdomains() {
        // Given
        user.setEmail("test@mail.example.com");

        // When
        boolean result = user.isValidEmail();

        // Then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("Should reject too short username")
    void shouldRejectTooShortUsername() {
        // Given
        user.setUsername("ab");  // Nur 2 Zeichen

        // When
        boolean result = user.isValidUsername();

        // Then
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("Should reject too long username")
    void shouldRejectTooLongUsername() {
        user.setUsername("a".repeat(21));  // 21 Zeichen

        assertThat(user.isValidUsername()).isFalse();
    }

    @Test
    @DisplayName("Should allow login for valid active user")
    void shouldAllowLoginForValidActiveUser() {
        // When
        boolean result = user.canLogin();

        // Then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("Should deny login for inactive user")
    void shouldDenyLoginForInactiveUser() {
        // Given
        user.setActive(false);

        // When
        boolean result = user.canLogin();

        // Then
        assertThat(result).isFalse();
    }
}
