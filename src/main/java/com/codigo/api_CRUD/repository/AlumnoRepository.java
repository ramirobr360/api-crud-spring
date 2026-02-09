package com.codigo.api_CRUD.repository;

import com.codigo.api_CRUD.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AlumnoRepository extends JpaRepository<Alumno, UUID> {
    boolean existsByEmailIgnoreCase(String email);
}