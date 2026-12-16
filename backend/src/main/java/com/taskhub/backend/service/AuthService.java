
package com.taskhub.backend.service;

import com.taskhub.backend.entity.Usuario;
import com.taskhub.backend.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.taskhub.backend.exception.CredencialesInvalidasException;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario iniciarSesion(String email, String password) {

        email = email.trim().toLowerCase();

        Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow(() -> new CredencialesInvalidasException("Credenciales incorrectas"));

        if(!passwordEncoder.matches(password, usuario.getPassword())) {
            throw new CredencialesInvalidasException("Credenciales incorrectas");
        }

        return usuario;

    }


}
