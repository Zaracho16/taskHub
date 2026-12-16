
package com.taskhub.backend.service;

import com.taskhub.backend.entity.Usuario;
import com.taskhub.backend.repository.UsuarioRepository;
import com.taskhub.backend.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.taskhub.backend.exception.CredencialesInvalidasException;
import com.taskhub.backend.security.JwtService;
import com.taskhub.backend.dto.LoginResponse;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse iniciarSesion(String email, String password) {

        email = email.trim().toLowerCase();

        Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow(() -> new CredencialesInvalidasException("Credenciales incorrectas"));

        if(!passwordEncoder.matches(password, usuario.getPassword())) {
            throw new CredencialesInvalidasException("Credenciales incorrectas");
        }

        String token = jwtService.generarToken(usuario.getId());

        return new LoginResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                token
        );

    }

}
