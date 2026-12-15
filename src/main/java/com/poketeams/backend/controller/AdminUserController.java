package com.poketeams.backend.controller;

import com.poketeams.backend.dto.request.AdminCreateUserRequest;
import com.poketeams.backend.dto.response.AuthResponse;
import com.poketeams.backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final AuthService authService;

    @PostMapping
    public ResponseEntity<AuthResponse> createUser(@Valid @RequestBody AdminCreateUserRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.createUserByAdmin(req));
    }

    @PatchMapping("/{id}/promote")
    public ResponseEntity<AuthResponse> promoteToAdmin(@PathVariable Long id) {
        return ResponseEntity.ok(authService.promoteToAdmin(id));
    }
}
