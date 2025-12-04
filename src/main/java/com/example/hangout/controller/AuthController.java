package com.example.hangout.controller;

import com.example.hangout.dto.*;
import com.example.hangout.serviceImpl.AuthService;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest req) {

        return ResponseEntity.ok(authService.signup(req));

    }

    @PostMapping("/verify-otp")
    public ResponseEntity<TokenResponse> verifyOtp(@RequestBody VerifyOtpRequest req) {
        return ResponseEntity.ok(authService.verifyOtp(req));
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest req) {
        // authenticate (throws exception if invalid)
//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword())
//        );
        System.out.println("User logged in successfully!");

        return ResponseEntity.ok(authService.login(req));
    }
}
