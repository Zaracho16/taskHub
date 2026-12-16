
package com.taskhub.backend.controller;

import com.taskhub.backend.dto.LoginRequest;
import com.taskhub.backend.dto.LoginResponse;
import com.taskhub.backend.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse iniciarSesion(@RequestBody LoginRequest request) {

        return authService.iniciarSesion(
                request.email(),
                request.password()
        );

    }

}
