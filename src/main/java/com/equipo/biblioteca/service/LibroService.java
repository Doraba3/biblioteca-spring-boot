package com.equipo.biblioteca.service;

import com.equipo.biblioteca.exception.BadRequestException;
import com.equipo.biblioteca.exception.NotFoundException;
import com.equipo.biblioteca.model.Libro;
import com.equipo.biblioteca.repository.LibroRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.Year;
import java.util.List;

@Service
public class LibroService {

    private final LibroRepository repo;

    public LibroService(LibroRepository repo) {
        this.repo = repo;
    }

    public Libro crear(Libro libro) {
        validar(libro);
        return repo.save(libro);
    }

    public List<Libro> listar() {
        return repo.findAll();
    }

    public Libro obtenerPorId(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Libro no encontrado con id " + id));
    }

    public Libro actualizar(Long id, Libro cambios) {
        validar(cambios);
        Libro existente = obtenerPorId(id);
        existente.setTitulo(cambios.getTitulo());
        existente.setAutor(cambios.getAutor());
        existente.setAnioPublicacion(cambios.getAnioPublicacion());
        existente.setDisponible(cambios.isDisponible());
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        Libro existente = obtenerPorId(id);
        repo.delete(existente);
    }

    public List<Libro> filtrarPorAutor(String autor) {
        if (!StringUtils.hasText(autor)) {
            throw new BadRequestException("El parámetro 'autor' no puede ser vacío");
        }
        return repo.findByAutorIgnoreCaseContaining(autor);
    }

    private void validar(Libro libro) {
        if (!StringUtils.hasText(libro.getTitulo())) {
            throw new BadRequestException("El título es obligatorio");
        }
        if (!StringUtils.hasText(libro.getAutor())) {
            throw new BadRequestException("El autor es obligatorio");
        }
        int year = libro.getAnioPublicacion();
        int max = Year.now().getValue() + 1; // permite próximos lanzamientos
        if (year < 1400 || year > max) {
            throw new BadRequestException("El año de publicación debe estar entre 1400 y " + max);
        }
    }
}
