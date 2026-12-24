package com.example.untitled.controller;

import com.example.untitled.dto.AuthResponse;
import com.example.untitled.dto.LoginRequest;
import com.example.untitled.entity.UserAuth;
import com.example.untitled.repository.UserAuthRepository;
import com.example.untitled.security.CustomUserDetailsService;
import com.example.untitled.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final CustomUserDetailsService customUserDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final UserAuthRepository userauthRepository;

    @PostMapping("/registration")
    public ResponseEntity<?> register(@RequestBody LoginRequest request) {
        if (userauthRepository.findByUsername(request.username()).isPresent()) {
            return ResponseEntity.badRequest().body("Пользователь уже существует");
        }

        UserAuth user = new UserAuth();
        user.setUsername(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole("USER");

        userauthRepository.save(user);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/auth")
    public AuthResponse login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(request.username());
        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(token);
    }
}
