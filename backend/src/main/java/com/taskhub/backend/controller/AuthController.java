
package com.taskhub.backend.controller;

import com.taskhub.backend.dto.LoginRequest;
import com.taskhub.backend.dto.UsuarioResponse;
import com.taskhub.backend.service.AuthService;
import org.springframework.web.bind.annotation.*;
import com.taskhub.backend.entity.Usuario;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public UsuarioResponse iniciarSesion(@RequestBody LoginRequest request) {

        Usuario usuario = authService.iniciarSesion(
                request.email(),
                request.password()
        );

        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail()
        );

    }

}
