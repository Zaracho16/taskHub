
package com.taskhub.backend.service;

import com.taskhub.backend.entity.Categoria;
import com.taskhub.backend.entity.Prioridad;
import com.taskhub.backend.entity.Usuario;
import com.taskhub.backend.repository.UsuarioRepository;
import com.taskhub.backend.repository.CategoriaRepository;
import com.taskhub.backend.repository.PrioridadRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.taskhub.backend.exception.EmailDuplicadoException;

import java.util.List;
import java.util.Locale;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final CategoriaRepository categoriaRepository;
    private final PrioridadRepository prioridadRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, CategoriaRepository categoriaRepository, PrioridadRepository prioridadRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.categoriaRepository = categoriaRepository;
        this.prioridadRepository = prioridadRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Transactional
    public Usuario registrarUsuario(String nombre, String email, String password) {

        email = email.trim().toLowerCase();

        if(usuarioRepository.existsByEmail(email)) {
            throw new EmailDuplicadoException("El correo electronico ya está registrado");
        }

        // Creamos el usuario
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setPassword(passwordEncoder.encode(password));

        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        // Creamos las categorias predeterminadas
        for(String nombreCategoria : List.of("Facultad", "Personal", "Trabajo")) {
            Categoria categoria = new Categoria();
            categoria.setNombre(nombreCategoria);
            categoria.setUsuario(usuarioGuardado);

            categoriaRepository.save(categoria);
        }

        // Creamos las prioridades predeterminadas
        for(String nombrePrioridad : List.of("Alta", "Media", "Baja")) {
            Prioridad prioridad = new Prioridad();
            prioridad.setNombre(nombrePrioridad);
            prioridad.setUsuario(usuarioGuardado);

            prioridadRepository.save(prioridad);
        }

        return usuarioGuardado;

    }

}
