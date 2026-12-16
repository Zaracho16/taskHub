
package com.taskhub.backend.dto;

public record LoginResponse(
        Long id,
        String nombre,
        String email,
        String token
) {
}
