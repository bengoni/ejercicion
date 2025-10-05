package com.ejemplo.bibliotecacache.repo;

import com.ejemplo.bibliotecacache.domain.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Long> { }
