package com.equipo.biblioteca.repository;

import com.equipo.biblioteca.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByAutorIgnoreCaseContaining(String autor);
}
