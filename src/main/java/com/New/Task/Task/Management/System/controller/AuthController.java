package com.New.Task.Task.Management.System.controller;

import com.New.Task.Task.Management.System.dto.AuthResponse;
import com.New.Task.Task.Management.System.dto.LoginRequest;
import com.New.Task.Task.Management.System.dto.UserRegistrationDto;
import com.New.Task.Task.Management.System.model.User;
import com.New.Task.Task.Management.System.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    

    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody UserRegistrationDto dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        User created = userService.register(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    private final com.New.Task.Task.Management.System.service.AuthService authService;

    @Autowired
    public AuthController(UserService userService, com.New.Task.Task.Management.System.service.AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse resp = authService.authenticate(request);
        return ResponseEntity.ok(resp);
    }
}
