package org.tech.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tech.dto.response.UserAppResponse;
import org.tech.service.UserAppService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserAppController {

    private final UserAppService userAppService;

    @GetMapping("/{username}")
    public ResponseEntity<UserAppResponse> getByUsername(@PathVariable String username) {
        return ResponseEntity.ok(userAppService.getByUsername(username));
    }

    @GetMapping
    public ResponseEntity<List<UserAppResponse>> getAllUsers() {
        return ResponseEntity.ok(userAppService.getAllUsers());
    }

    @DeleteMapping("/{username}")
    public ResponseEntity<Void> deleteUser(@PathVariable String username) {
        userAppService.deleteUser(username);
        return ResponseEntity.noContent().build();
    }
}