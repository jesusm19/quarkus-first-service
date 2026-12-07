# Quarkus First Service

Servicio REST de ejemplo construido con **Java 25**, **Quarkus 3.33 LTS** y **Maven**. Proporciona endpoints de saludos, validación de datos y documentación OpenAPI mediante Swagger UI.

## Contenido

- [Características](#características)
- [Tecnologías](#tecnologías)
- [Requisitos](#requisitos)
- [Ejecución](#ejecución)
- [API REST](#api-rest)
- [Documentación](#documentación)
- [Pruebas](#pruebas)
- [Empaquetado](#empaquetado)
- [Configuración](#configuración)
- [Estructura del proyecto](#estructura-del-proyecto)

## Características

- Respuesta de saludo en JSON, XML, PDF o CSV mediante negociación de contenido.
- Generación de archivos PDF y CSV descargables.
- Endpoints para recibir parámetros de ruta, parámetros de consulta y encabezados HTTP.
- Validación de usuarios y productos con Jakarta Bean Validation.
- Documentación interactiva con MicroProfile OpenAPI y Swagger UI.
- Recarga automática en modo desarrollo gracias a Quarkus live reload.

## Tecnologías

- Java 25
- Quarkus 3.33 LTS
- Maven
- Jakarta REST
- Jackson y JAXB
- Hibernate Validator
- OpenPDF
- SmallRye OpenAPI
- JUnit 5 y REST Assured

## Requisitos

- JDK 25
- Maven 3.8 o posterior

Puede comprobar las instalaciones con:

```powershell
java -version
mvn -version
```

## Ejecución

Desde la raíz del proyecto, inicia la aplicación en modo desarrollo:

```powershell
mvn quarkus:dev
```

La aplicación estará disponible en `http://localhost:8080`.

Al modificar una clase o `src/main/resources/application.properties`, Quarkus recompila la aplicación y aplica la modificación sin reiniciar el proceso. Para detener el modo de desarrollo, pulse `Ctrl+C` en la terminal.

## API REST

### Obtener un saludo

```http
GET /hello
```

Devuelve JSON de forma predeterminada:

```json
{
  "name": "Jesus",
  "age": 37,
  "message": "Hello from Quarkus REST"
}
```

Puede seleccionar el formato mediante el encabezado `Accept`:

| Accept | Respuesta |
|---|---|
| `application/json` | Objeto JSON |
| `application/xml` | Documento XML |
| `application/pdf` | Archivo `greeting.pdf` |
| `text/csv` | Archivo `greeting.csv` |

Ejemplos:

```powershell
curl.exe -H "Accept: application/json" http://localhost:8080/hello
curl.exe -H "Accept: application/xml" http://localhost:8080/hello
curl.exe -H "Accept: application/pdf" -o greeting.pdf http://localhost:8080/hello
curl.exe -H "Accept: text/csv" -o greeting.csv http://localhost:8080/hello
```

Si el formato solicitado no está soportado, la API responde con `406 Not Acceptable`.

### Obtener un saludo por nombre

```http
GET /hello/{name}
```

Ejemplo:

```powershell
curl.exe http://localhost:8080/hello/John
```

Respuesta:

```json
{
  "name": "John"
}
```

El nombre debe tener entre 4 y 10 caracteres. Los valores fuera de ese rango producen `400 Bad Request`.

### Obtener parámetros

```http
GET /hello/parameters
```

Parámetros obligatorios:

- `queryParam`: texto no vacío.
- `age`: número entero igual o mayor que cero.
- Encabezado `X-Custom-Header`: texto no vacío.

Ejemplo:

```powershell
curl.exe -G "http://localhost:8080/hello/parameters" ^
  --data-urlencode "queryParam=query-value" ^
  --data-urlencode "age=25" ^
  -H "X-Custom-Header: header-value"
```

Respuesta:

```json
{
  "queryParam": "query-value",
  "age": 25,
  "headerValue": "header-value"
}
```

Los parámetros ausentes, vacíos o inválidos producen `400 Bad Request`.

### Crear usuario

```http
POST /users
Content-Type: application/json
```

Ejemplo:

```powershell
curl.exe -X POST "http://localhost:8080/users" ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Jane Doe\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"age\":30,\"email\":\"jane.doe@example.com\"}"
```

El servicio valida y devuelve los datos recibidos:

| Campo | Validación |
|---|---|
| `name` | No vacío |
| `firstName` | No vacío |
| `lastName` | No vacío |
| `age` | No nulo y mayor o igual que cero |
| `email` | No vacío y con formato de correo válido |

Un cuerpo inválido produce `400 Bad Request`.

### Crear producto

```http
POST /products
Content-Type: application/json
```

Ejemplo:

```powershell
curl.exe -X POST "http://localhost:8080/products" ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Keyboard\",\"price\":49.99,\"quantity\":0}"
```

| Campo | Validación |
|---|---|
| `name` | No vacío |
| `price` | No nulo y mayor que cero |
| `quantity` | No nulo y mayor o igual que cero |

Un cuerpo inválido produce `400 Bad Request`.

## Documentación

Con la aplicación iniciada:

- Swagger UI: `http://localhost:8080/swagger-ui`
- Documento OpenAPI: `http://localhost:8080/q/openapi`
- Quarkus Dev UI: `http://localhost:8080/q/dev`

Swagger UI está incluido siempre, tanto en desarrollo como en los demás modos de ejecución.

## Pruebas

Ejecuta todas las pruebas unitarias e integración soportadas por el perfil de Maven:

```powershell
mvn test
```

Las pruebas utilizan `@QuarkusTest`, JUnit 5 y REST Assured. Cubren los formatos del endpoint de saludo, validaciones de parámetros, usuarios y productos, y la disponibilidad de Swagger UI y OpenAPI.

## Empaquetado

Construye el artefacto ejecutable:

```powershell
mvn package
```

El JAR generado puede iniciarse con:

```powershell
java -jar target/quarkus-app/quarkus-run.jar
```

El proyecto también contiene un perfil Maven `native` que requiere un entorno compatible con GraalVM/Native Image:

```powershell
mvn package -Dnative
```

## Configuración

La configuración principal se encuentra en `src/main/resources/application.properties`.

| Propiedad | Valor predeterminado | Descripción |
|---|---|---|
| `quarkus.application.name` | `quarkus-first-service` | Nombre de la aplicación |
| `quarkus.http.port` | `8080` | Puerto HTTP |
| `quarkus.live-reload.instrumentation` | `true` | Habilita la instrumentación para live reload |
| `quarkus.test.continuous-testing` | `enabled` | Habilita pruebas continuas en modo desarrollo |
| `quarkus.smallrye-openapi.path` | `/q/openapi` | Ruta del documento OpenAPI |
| `quarkus.swagger-ui.always-include` | `true` | Incluye Swagger UI en todos los modos |
| `quarkus.swagger-ui.path` | `/swagger-ui` | Ruta de Swagger UI |

El puerto puede modificarse temporalmente al iniciar la aplicación:

```powershell
mvn quarkus:dev -Dquarkus.http.port=8081
```

## Estructura del proyecto

```text
src/
├── main/
│   ├── java/com/jmgr/first/
│   │   ├── controller/     Recursos REST
│   │   ├── service/        Servicios y generación de CSV/PDF
│   │   └── model/          Modelos y datos de entrada/salida
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/jmgr/first/ Pruebas REST con JUnit 5
```
