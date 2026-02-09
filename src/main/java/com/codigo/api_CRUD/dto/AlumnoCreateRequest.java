package com.codigo.api_CRUD.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record AlumnoCreateRequest(
        @NotBlank String nombre,
        @Min(0) int edad,
        @NotBlank @Email String email
) {}