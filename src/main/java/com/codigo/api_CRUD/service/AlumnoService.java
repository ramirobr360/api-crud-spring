package com.codigo.api_CRUD.service;

import com.codigo.api_CRUD.dto.AlumnoCreateRequest;
import com.codigo.api_CRUD.dto.AlumnoResponse;
import com.codigo.api_CRUD.dto.AlumnoUpdateRequest;
import com.codigo.api_CRUD.exception.BusinessException;
import com.codigo.api_CRUD.model.Alumno;
import com.codigo.api_CRUD.repository.AlumnoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AlumnoService {

    private final AlumnoRepository repo;

    public AlumnoService(AlumnoRepository repo) {
        this.repo = repo;
    }

    // 1) Crear alumno
    public AlumnoResponse crear(AlumnoCreateRequest req) {
        // Regla 1
        if (req.edad() < 16) {
            throw new BusinessException(HttpStatus.BAD_REQUEST, "No se puede registrar alumno menor de 16 años");
        }
        // Regla 2
        if (repo.existsByEmailIgnoreCase(req.email())) {
            throw new BusinessException(HttpStatus.CONFLICT, "Ya existe un alumno con ese email");
        }
        // Regla 3
        Alumno a = new Alumno();
        a.setId(UUID.randomUUID());
        a.setNombre(req.nombre());
        a.setEdad(req.edad());
        a.setEmail(req.email());
        a.setActivo(true);
        a.setFechaRegistro(LocalDateTime.now());

        repo.save(a);
        return toResponse(a);
    }

    // 2) Listar alumnos
    public List<AlumnoResponse> listar() {
        return repo.findAll().stream().map(this::toResponse).toList();
    }

    // 3) Obtener alumno por ID
    public AlumnoResponse obtener(UUID id) {
        Alumno a = repo.findById(id)
                .orElseThrow(() -> new BusinessException(HttpStatus.NOT_FOUND, "Alumno no encontrado"));
        return toResponse(a);
    }

    // 4) Actualizar alumno
    public AlumnoResponse actualizar(UUID id, AlumnoUpdateRequest req) {
        Alumno a = repo.findById(id)
                .orElseThrow(() -> new BusinessException(HttpStatus.NOT_FOUND, "Alumno no encontrado"));

        // Regla 4: inactivo solo puede volver a activarse
        if (!a.isActivo()) {
            throw new BusinessException(HttpStatus.BAD_REQUEST, "Alumno inactivo: solo puede reactivarse");
        }

        // Regla 2 en update (si cambia email)
        if (!a.getEmail().equalsIgnoreCase(req.email()) && repo.existsByEmailIgnoreCase(req.email())) {
            throw new BusinessException(HttpStatus.CONFLICT, "Ya existe un alumno con ese email");
        }

        a.setNombre(req.nombre());
        a.setEdad(req.edad());
        a.setEmail(req.email());

        repo.save(a);
        return toResponse(a);
    }

    // 5) Desactivar alumno (lógico)
    public AlumnoResponse desactivar(UUID id) {
        Alumno a = repo.findById(id)
                .orElseThrow(() -> new BusinessException(HttpStatus.NOT_FOUND, "Alumno no encontrado"));

        // Regla 5
        a.setActivo(false);

        repo.save(a);
        return toResponse(a);
    }

    // Reactivación (Regla 6)
    public AlumnoResponse activar(UUID id) {
        Alumno a = repo.findById(id)
                .orElseThrow(() -> new BusinessException(HttpStatus.NOT_FOUND, "Alumno no encontrado"));

        if (a.isActivo()) {
            return toResponse(a);
        }

        // Regla 6
        if (a.getEdad() < 18) {
            throw new BusinessException(HttpStatus.BAD_REQUEST, "No se puede reactivar si es menor de 18 años");
        }

        a.setActivo(true);
        repo.save(a);
        return toResponse(a);
    }

    private AlumnoResponse toResponse(Alumno a) {
        return new AlumnoResponse(
                a.getId(),
                a.getNombre(),
                a.getEdad(),
                a.getEmail(),
                a.isActivo(),
                a.getFechaRegistro()
        );
    }
}