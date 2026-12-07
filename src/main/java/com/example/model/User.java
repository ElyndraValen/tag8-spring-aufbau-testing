package com.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.regex.Pattern;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    // Stand nach Schritt 11 (TDD, REFACTOR): Pattern nur einmal kompiliert, Subdomains erlaubt
    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Za-z0-9+_.-]+@([A-Za-z0-9-]+\\.)+[A-Za-z]{2,}$");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private boolean active = true;

    private LocalDateTime createdAt = LocalDateTime.now();

    // Business Logic - DAS testen wir!
    public boolean isValidEmail() {
        if (email == null) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public boolean isValidUsername() {
        return username != null && username.length() >= 3 && username.length() <= 20;
    }

    public boolean canLogin() {
        return active && isValidEmail() && isValidUsername();
    }
}
