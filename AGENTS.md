# Contexto del proyecto

## Resumen

`quarkus-first-service` es un servicio REST de ejemplo construido con Quarkus. Expone un endpoint de saludo y documentación OpenAPI/Swagger UI.

## Stack

- Java 25
- Quarkus 3.33 LTS
- Maven
- Jakarta REST
- Jackson
- Eclipse MicroProfile OpenAPI / SmallRye OpenAPI
- JUnit 5 y REST Assured
- Quarkus Dev mode con live reload

## Identidad y versión

- GroupId: `com.jmgr.first`
- ArtifactId: `quarkus-first-service`
- Versión: `1.0.0-SNAPSHOT`

## Estructura

- `pom.xml`: dependencias, plugins y perfil native.
- `src/main/java/com/jmgr/first/controller/`: controladores REST y mapeo de endpoints HTTP.
- `src/main/java/com/jmgr/first/service/`: reglas de negocio y coordinación de operaciones.
- `src/main/java/com/jmgr/first/repository/`: acceso y persistencia de datos.
- `src/main/java/com/jmgr/first/model/`: modelos utilizados por la API y las capas de aplicación.
- `src/main/java/com/jmgr/first/entity/`: entidades persistentes.
- `src/main/java/com/jmgr/first/exception/`: excepciones y manejo de errores de la aplicación.
- `src/main/java/com/jmgr/first/util/`: clases auxiliares reutilizables.
- `src/main/java/com/jmgr/first/config/`: configuración y creación de componentes de aplicación.
- `src/main/resources/application.properties`: configuración HTTP, live reload, OpenAPI y Swagger UI.
- `src/test/java/com/jmgr/first/`: pruebas JUnit de Quarkus y REST Assured.
- `README.md`: instrucciones básicas de ejecución.

## API actual

- `GET /hello`: devuelve una respuesta JSON con los campos `name`, `age` y `message`.
- `GET /swagger-ui`: interfaz Swagger UI.
- `GET /q/openapi`: documento OpenAPI.
- `GET /q/dev`: Quarkus Dev UI.

## Configuración

La aplicación escucha en el puerto `8080`. Los ajustes principales están en `src/main/resources/application.properties`.

Swagger UI está habilitado siempre mediante `quarkus.swagger-ui.always-include=true`. Las respuestas y endpoints documentados deben mantener coherencia con esta configuración.

## Comandos

Ejecutar en desarrollo con live reload:

```bash
mvn quarkus:dev
```

Ejecutar las pruebas:

```bash
mvn test
```

Crear el paquete:

```bash
mvn package
```

Ejecutar el JAR generado:

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

## Convenciones de cambios

- Mantener el paquete base `com.jmgr.first`.
- Usar camel case en variables, métodos, parámetros y atributos: iniciar con minúscula, por ejemplo `userName`, `getGreeting()` y `requestCount`.
- Usar UpperCamelCase en nombres de clases, interfaces, records y enums: iniciar con mayúscula. Las clases existentes siguen este estándar, por ejemplo `GreetingResource` y `GreetingResourceTest`.
- No usar guiones bajos, nombres separados por espacios ni abreviaturas ambiguas en identificadores Java.
- Mantener abreviaturas conocidas en formato coherente con UpperCamelCase, por ejemplo `HttpClient` y `ApiResponse`.
- Usar anotaciones Jakarta REST en recursos REST.
- Para validar cadenas no nulas, no vacías y no compuestas solo por espacios, usar únicamente `@NotBlank`; no combinarlo redundantemente con `@NotNull` o `@NotEmpty`.
- Mantener los endpoints documentados con MicroProfile OpenAPI, incluyendo resumen y descripción cuando corresponda.
- Agregar o actualizar pruebas `@QuarkusTest` junto con cambios en endpoints.
- Usar REST Assured para probar HTTP y JUnit 5 para la estructura de las pruebas.
- Mantener `application.properties` organizado por secciones y perfiles.
- No generar artefactos ni modificar `target/` manualmente.
- Usar UTF-8 y mantener las clases y mensajes consistentes con el estilo existente.

## Validación mínima

Antes de finalizar cambios funcionales:

1. Ejecutar `mvn test`.
2. Verificar que `/hello`, `/q/openapi` y `/swagger-ui` siguen disponibles.
3. Confirmar que no se agregaron dependencias o cambios de configuración innecesarios.
