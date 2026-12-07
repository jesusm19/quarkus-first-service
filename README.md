# Quarkus-first-service

- Java 25 · Quarkus 3.33 LTS · Maven
- Extensiones: Quarkus REST Jackson y JAXB, SmallRye OpenAPI (incluye Swagger UI)

## Modo desarrollo (live coding / hot reload)
    mvn quarkus:dev

- API:        http://localhost:8080/hello
- Swagger UI: http://localhost:8080/swagger-ui
- OpenAPI:    http://localhost:8080/q/openapi
- Dev UI:     http://localhost:8080/q/dev

`GET /hello` negocia el formato según `Accept`: JSON (`application/json`), XML (`application/xml`), PDF (`application/pdf`) o CSV (`text/csv`). JSON es el formato predeterminado.

Edita cualquier clase o `application.properties` y recarga la petición: Quarkus recompila al vuelo.

## Empaquetar
    mvn package
    java -jar target/quarkus-app/quarkus-run.jar
