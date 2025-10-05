package com.ejemplo.bibliotecacache.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Libro {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String autor;
    private Integer anio;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    public enum Estado { DISPONIBLE, PRESTADO }
}
