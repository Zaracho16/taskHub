
package com.taskhub.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.taskhub.backend.dto.EstadoResponse;

@RestController
public class HelloController {

    @GetMapping("/api/saludo")
    public String saludo() {
        return "¡Bienvenido a TaskHub!";
    }

    @GetMapping("/api/estado")
    public EstadoResponse estado() {
        return new EstadoResponse("TaskHub API Funcionanado correctamente", "UP");
    }

}
