package org.tech.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tech.dto.request.CreateUserAppRequest;
import org.tech.dto.response.UserAppResponse;
import org.tech.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserAppResponse> register(@RequestBody @Valid CreateUserAppRequest request) {
        UserAppResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<UserAppResponse> login(@RequestParam String username, @RequestParam String password) {
        UserAppResponse response = authService.login(username, password);
        return ResponseEntity.ok(response);
    }
}