package com.example.controller;

import com.example.model.User;
import com.example.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User Management", description = "APIs für User-Verwaltung")
public class UserController {

    private final UserService userService;

    @Operation(
        summary = "Neuen User erstellen",
        description = "Erstellt einen neuen User mit validiertem Username und Email"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "User erfolgreich erstellt",
            content = @Content(schema = @Schema(implementation = User.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Ungültige Eingabedaten"
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Username oder Email existiert bereits"
        )
    })
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User created = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "User nach Username suchen")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User gefunden"),
        @ApiResponse(responseCode = "404", description = "User nicht gefunden")
    })
    @GetMapping("/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        return userService.findByUsername(username)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Alle aktiven User auflisten")
    @GetMapping("/active")
    public ResponseEntity<List<User>> getActiveUsers() {
        return ResponseEntity.ok(userService.findActiveUsers());
    }
}
