package com.telco.smsplatform.db.controller;

import com.telco.smsplatform.db.dto.LoginRequest;
import com.telco.smsplatform.db.dto.SignupResponse;
import com.telco.smsplatform.db.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request.getUsername(), request.getPassword());
        if (token == null) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        return ResponseEntity.ok().body(token);
    }

    @PostMapping("/signup")
    public SignupResponse signup(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.signup(request.getUsername(), request.getPassword())).getBody();
    }
}
