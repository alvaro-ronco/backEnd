package com.daw.quickShip.v2.DTOs;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO for creating a new audit entry.
 */
public record AuditLogDTO(
        @NotBlank(message = "El nombre de usuario no puede estar vacío")
        String username,
        @NotBlank(message = "La acción no puede estar vacía")
        String action

) {}
