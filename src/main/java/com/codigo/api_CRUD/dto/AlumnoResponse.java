package com.codigo.api_CRUD.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record AlumnoResponse(
        UUID id,
        String nombre,
        int edad,
        String email,
        boolean activo,
        LocalDateTime fechaRegistro
) {}