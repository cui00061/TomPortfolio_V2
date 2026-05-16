package com.tomcui.portfolioV2.controller;

import com.tomcui.portfolioV2.dto.AuthResponse;
import com.tomcui.portfolioV2.dto.LoginRequest;
import com.tomcui.portfolioV2.util.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final String adminUsername;
    private final String adminPassword;

    public AuthController(JwtUtil jwtUtil,
                          @Value("${admin.username}") String adminUsername,
                          @Value("${admin.password}") String adminPassword) {
        this.jwtUtil = jwtUtil;
        this.adminUsername = adminUsername;
        this.adminPassword = adminPassword;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        if (adminUsername.equals(request.username()) && adminPassword.equals(request.password())) {
            return ResponseEntity.ok(new AuthResponse(jwtUtil.generateToken(request.username())));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}
