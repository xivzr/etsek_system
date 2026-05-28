package com.WS101.etsek_system.controller;

import com.WS101.etsek_system.model.User;
import com.WS101.etsek_system.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")

public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public User login(@RequestBody User loginData) {

        return authService.login(
                loginData.getEmail(),
                loginData.getPassword()
        );
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return authService.register(user);
    }
}