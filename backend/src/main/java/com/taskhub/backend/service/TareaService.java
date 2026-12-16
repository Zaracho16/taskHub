
package com.taskhub.backend.service;

import com.taskhub.backend.dto.TareaResponse;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

import java.util.List;

import com.taskhub.backend.dto.TareaResponse;

@Service
public class TareaService {

    private final DataSource dataSource;

    public TareaService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public boolean verificarConexion() {
        try ( Connection conexion = dataSource.getConnection() ) {
            return conexion.isValid(2);
        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar con la db");
        }
    }

    public List<TareaResponse> listarTareas() {
        return List.of(
                new TareaResponse(
                        1L,
                        "Estudiar Spring Boot",
                        "Aprender arquitectura por capas",
                        false
                ),
                new TareaResponse(
                        2L,
                        "Practicar Java",
                        "Repasar colecciones y POO",
                        true
                ),
                new TareaResponse(
                        3L,
                        "Construir TaskHub",
                        "Desarrollar el backend",
                        false
                )
        );
    }

}
