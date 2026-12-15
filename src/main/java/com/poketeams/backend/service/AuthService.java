package com.poketeams.backend.service;

import com.poketeams.backend.dto.request.AdminCreateUserRequest;
import com.poketeams.backend.dto.request.LoginRequest;
import com.poketeams.backend.dto.request.RegisterRequest;
import com.poketeams.backend.dto.response.AuthResponse;
import com.poketeams.backend.entity.Role;
import com.poketeams.backend.entity.User;
import com.poketeams.backend.repository.IUserRepository;
import com.poketeams.backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        if(userRepository.existsByUsername(req.username()) || userRepository.existsByEmail(req.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username or Email already exists");
        }
        User user = User.builder()
                .username(req.username())
                .email(req.email())
                .password(passwordEncoder.encode(req.password()))
                .role(Role.ROLE_USER)
                .build();
        userRepository.save(user);
        String token = jwtService.generateToken(user);
        return  new AuthResponse(token, user.getUsername(), user.getRole().name());
    }

    public AuthResponse login(LoginRequest req) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));

        User user = userRepository.findByUsername(req.username())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return  new AuthResponse(jwtService.generateToken(user), user.getUsername(), user.getRole().name());
    }

    @Transactional
    public AuthResponse createUserByAdmin(AdminCreateUserRequest req) {
        if (userRepository.existsByUsername(req.username()) || userRepository.existsByEmail(req.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username or Email already exists");
        }
        User user = User.builder()
                .username(req.username())
                .email(req.email())
                .password(passwordEncoder.encode(req.password()))
                .role(req.role())
                .build();
        userRepository.save(user);
        return new AuthResponse(jwtService.generateToken(user), user.getUsername(), user.getRole().name());
    }

    @Transactional
    public AuthResponse promoteToAdmin(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        user.setRole(Role.ROLE_ADMIN);
        userRepository.save(user);
        return new AuthResponse(jwtService.generateToken(user), user.getUsername(), user.getRole().name());
    }
}
