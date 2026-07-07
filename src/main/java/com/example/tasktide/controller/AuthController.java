package com.example.tasktide.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.tasktide.dto.AuthResponseDTO;
import com.example.tasktide.dto.LoginRequestDTO;
import com.example.tasktide.dto.RegisterRequestDTO;
import com.example.tasktide.dto.UserDTO;

import com.example.tasktide.service.AuthService;
import com.example.tasktide.service.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthService authService,
                          AuthenticationManager authenticationManager,
                          JwtService jwtService) {

        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
public UserDTO register(@RequestBody RegisterRequestDTO request) {

    return authService.register(request);
}

    @PostMapping("/login")
    public AuthResponseDTO login(@RequestBody LoginRequestDTO dto) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                dto.getEmail(),
                                dto.getPassword()));

        if (authentication.isAuthenticated()) {

            String token = jwtService.generateToken(dto.getEmail());

            return new AuthResponseDTO(token, "Login Successful");
        }

        return new AuthResponseDTO(null, "Invalid Email or Password");
    }
}