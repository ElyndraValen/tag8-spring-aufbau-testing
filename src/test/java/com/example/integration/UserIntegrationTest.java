package com.example.integration;

import com.example.model.User;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
@DisplayName("User Integration Tests")
class UserIntegrationTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    @DisplayName("Should create user with all components working together")
    void shouldCreateUserWithAllComponents() {
        // Given
        User user = new User();
        user.setUsername("integrationtest");
        user.setEmail("integration@example.com");
        user.setPassword("password123");
        user.setActive(true);

        // When
        User created = userService.createUser(user);

        // Then
        assertThat(created.getId()).isNotNull();
        assertThat(created.getUsername()).isEqualTo("integrationtest");

        // Verify in Database
        Optional<User> found = userRepository.findById(created.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getPassword()).isNotEqualTo("password123"); // Hashed!
    }

    @Test
    @DisplayName("Should prevent duplicate username")
    void shouldPreventDuplicateUsername() {
        // Given
        User user1 = new User();
        user1.setUsername("duplicate");
        user1.setEmail("user1@example.com");
        user1.setPassword("password");

        User user2 = new User();
        user2.setUsername("duplicate");
        user2.setEmail("user2@example.com");
        user2.setPassword("password");

        // When
        userService.createUser(user1);

        // Then
        assertThatThrownBy(() -> userService.createUser(user2))
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("Username already exists");
    }
}
