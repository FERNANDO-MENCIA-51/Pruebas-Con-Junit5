## Pruebas de Microservicios con JUnit 5

Este proyecto en Java/Maven demuestra cómo automatizar pruebas de una API REST pública (`https://jsonplaceholder.typicode.com`) utilizando **JUnit 5**, **HttpClient** (JDK) y **Jackson**, con foco en buenas prácticas de QA Automation para arquitecturas de microservicios.

---

### Estructura de carpetas principal

```text
demo-aaa-pattern/
├─ pom.xml
├─ README.md
├─ src
│  ├─ main
│  │  └─ java
│  │     └─ pe
│  │        └─ edu
│  │           └─ vallegrande
│  │              └─ demo_aaa_pattern
│  │                 └─ DemoAaaPatternApplication.java
│  └─ test
│     └─ java
│        └─ pe
│           └─ edu
│              └─ vallegrande
│                 └─ demo_aaa_pattern
│                    └─ MicroservicesTest.java
```

---

### Dependencias utilizadas

- **JUnit 5 (`junit-jupiter-api`, `junit-jupiter-engine`)**  
  - Framework de pruebas moderno para Java.  
  - Permite escribir tests limpios utilizando anotaciones como `@Test`, `@BeforeAll`, etc.

- **HttpClient (java.net.http, JDK 11+)**  
  - Cliente HTTP del propio Java. Se usa en las pruebas para llamar a la API sin depender de proxy ni configuración externa.

- **Jackson (`com.fasterxml.jackson.core:jackson-databind`)**  
  - Librería para leer y validar el JSON de las respuestas en los tests.

- **Spring Boot (ya existente en el proyecto)**  
  - El proyecto parte de una plantilla de Spring Boot, aunque para este reto en concreto nos centramos en pruebas a una API externa (no en el backend propio).

Todas estas dependencias están definidas en el archivo `pom.xml`.

---

### Descripción de las pruebas (`MicroservicesTest.java`)

En la clase `MicroservicesTest` se implementan tres casos de prueba clave:

1. **Test 1 (GET /users/1)**  
   - Verifica:
     - Código de estado **200**.  
     - Que el campo `"id"` sea igual a **1**.  
     - Que el campo `"name"` no sea nulo.

2. **Test 2 (POST /posts)**  
   - Envía un body JSON con `title`, `body` y `userId`.  
   - Verifica:
     - Código de estado **201** (Created).  
     - Que el response contenga un campo `"id"` generado (no nulo).

3. **Test 3 (Error 404 en recurso inexistente)**  
   - Hace un GET a `/posts/9999`.  
   - Verifica:
     - Código de estado **404** (Not Found) para un recurso inexistente.

Cada test está comentado en español, explicando:

- El uso de anotaciones de JUnit (`@Test`, `@BeforeAll`, `@DisplayName`).  
- El patrón **given-when-then** en los comentarios de cada test.  
- El objetivo funcional de la prueba desde la perspectiva de QA.

---

### Cómo ejecutar las pruebas

Requisitos previos:

- Tener instalado **Java 17** (o compatible con la versión configurada en `pom.xml`).  
- Tener instalado **Maven** (por ejemplo `mvn -v` en la terminal para verificar).

Pasos:

1. Abrir una terminal en la raíz del proyecto (`demo-aaa-pattern`).  
2. Ejecutar:

```bash
mvn test
```

Maven descargará las dependencias necesarias (JUnit 5, Jackson, etc.) y ejecutará los tests definidos en `MicroservicesTest.java`.

Si estás usando un IDE (IntelliJ, Eclipse, VS Code con soporte Maven), también puedes:

- Navegar hasta la clase `MicroservicesTest`.  
- Ejecutar las pruebas directamente con el runner de JUnit del IDE (clic derecho > Run tests).

---

### Conclusión: importancia de estas pruebas en microservicios

En una arquitectura de microservicios, los servicios se comunican entre sí a través de APIs REST (u otros protocolos). Por ello:

- **Validar respuestas exitosas (200, 201)** garantiza que los contratos de los endpoints se cumplen y que los consumidores reciben los datos que esperan.  
- **Validar respuestas de error (404, 500, etc.)** es igual de crítico, ya que asegura que los servicios se comporten de forma predecible ante escenarios negativos, mejorando la resiliencia del sistema.  
- **Automatizar estas validaciones con JUnit 5** permite detectar regresiones rápidamente, integrando las pruebas en pipelines de CI/CD y aumentando la confianza en cada despliegue.

Este tipo de pruebas es una base esencial para asegurar la calidad de las integraciones en ecosistemas de microservicios modernos.

