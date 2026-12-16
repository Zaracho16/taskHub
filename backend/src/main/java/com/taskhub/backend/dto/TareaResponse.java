
package com.taskhub.backend.dto;

public record TareaResponse(
        Long id,
        String titulo,
        String descripcion,
        boolean completada
) {

}