# biblioteca-cache

Microservicio de libros con **Spring Boot 3** y **@Cacheable**.

## Requisitos
- Java 17+
- Maven 3.9+

## Ejecutar
```bash
mvn spring-boot:run
```

## Probar caché
Primero:
```bash
curl -s http://localhost:8080/libros/1 | jq
```
Verás en consola: `Consultando BD para libro id=1`

Segundo (mismo id):
```bash
curl -s http://localhost:8080/libros/1 | jq
```
Ya **no** verás el log (viene de la **caché**).

Actualizar (invalida caché del id):
```bash
curl -X PUT http://localhost:8080/libros/1   -H "Content-Type: application/json"   -d '{"titulo":"Clean Code (2a ed.)","autor":"Robert C. Martin","anio":2008,"estado":"DISPONIBLE"}'
```

Luego lee otra vez `/libros/1` y verás que vuelve a consultar BD una vez.
