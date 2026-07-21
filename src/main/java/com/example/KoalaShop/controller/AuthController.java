package com.example.KoalaShop.controller;

import com.example.KoalaShop.dto.request.LoginRequest;
import com.example.KoalaShop.dto.request.UserRequest;
import com.example.KoalaShop.dto.response.JwtResponse;
import com.example.KoalaShop.entity.Role;
import com.example.KoalaShop.entity.User;
import com.example.KoalaShop.security.JwtUtil;
import com.example.KoalaShop.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
            String token = jwtUtil.generateToken(request.getEmail());
            return ResponseEntity.ok(new JwtResponse(token));
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRequest request) {
        if (userService.findUserByEmail(request.email()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already in use");
        }

        Set<Role> roles = request.roleIds().isEmpty() ? Set.of(Role.USER) :
                (request.roleIds().stream().map(id -> id.equals(1L) ? Role.ADMIN : Role.USER).collect(java.util.stream.Collectors.toSet()));

        User user = User.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .enabled(request.enabled() == null || request.enabled())
                .roles(roles)
                .build();

        try {
            userService.saveRegisteredUser(user);
            URI location = URI.create("/users/" + user.getId());
            return ResponseEntity.created(location).body("User registered");
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Registration failed: " + ex.getMessage());
        }
    }
}

