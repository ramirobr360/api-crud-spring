package com.codigo.api_CRUD.controller;

import com.codigo.api_CRUD.dto.AlumnoCreateRequest;
import com.codigo.api_CRUD.dto.AlumnoResponse;
import com.codigo.api_CRUD.dto.AlumnoUpdateRequest;
import com.codigo.api_CRUD.service.AlumnoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/alumnos")
public class AlumnoController {

    private final AlumnoService service;

    public AlumnoController(AlumnoService service) {
        this.service = service;
    }

    // 1) Crear alumno
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlumnoResponse crear(@Valid @RequestBody AlumnoCreateRequest req) {
        return service.crear(req);
    }

    // 2) Listar alumnos
    @GetMapping
    public List<AlumnoResponse> listar() {
        return service.listar();
    }

    // 3) Obtener alumno por ID
    @GetMapping("/{id}")
    public AlumnoResponse obtener(@PathVariable UUID id) {
        return service.obtener(id);
    }

    // 4) Actualizar alumno
    @PutMapping("/{id}")
    public AlumnoResponse actualizar(@PathVariable UUID id, @Valid @RequestBody AlumnoUpdateRequest req) {
        return service.actualizar(id, req);
    }

    // 5) Desactivar (lógico)
    @PatchMapping("/{id}/desactivar")
    public AlumnoResponse desactivar(@PathVariable UUID id) {
        return service.desactivar(id);
    }

    // Reactivar
    @PatchMapping("/{id}/activar")
    public AlumnoResponse activar(@PathVariable UUID id) {
        return service.activar(id);
    }
}