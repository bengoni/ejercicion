package com.ejemplo.bibliotecacache.service;

import com.ejemplo.bibliotecacache.domain.Libro;
import com.ejemplo.bibliotecacache.repo.LibroRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class LibroService {
    private static final Logger log = LoggerFactory.getLogger(LibroService.class);
    private final LibroRepository repo;

    public LibroService(LibroRepository repo) { this.repo = repo; }

    @Cacheable(cacheNames = "libros", key = "#id")
    public Libro obtenerPorId(Long id) {
        log.info("Consultando BD para libro id={}", id);
        return repo.findById(id).orElseThrow(() ->
            new NoSuchElementException("Libro no encontrado: " + id));
    }

    @CacheEvict(cacheNames = "libros", key = "#libro.id")
    public Libro actualizar(Libro libro) {
        return repo.save(libro);
    }
}
