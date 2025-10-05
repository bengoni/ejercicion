package com.ejemplo.bibliotecacache;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class BibliotecaCacheApplication {
    public static void main(String[] args) {
        SpringApplication.run(BibliotecaCacheApplication.class, args);
    }
}
