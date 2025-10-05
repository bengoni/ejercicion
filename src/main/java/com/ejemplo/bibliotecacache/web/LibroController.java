package com.ejemplo.bibliotecacache.web;

import com.ejemplo.bibliotecacache.domain.Libro;
import com.ejemplo.bibliotecacache.service.LibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) { this.service = service; }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> getLibro(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Libro> updateLibro(@PathVariable Long id, @RequestBody Libro input) {
        input.setId(id);
        return ResponseEntity.ok(service.actualizar(input));
    }
}
