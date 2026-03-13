package pe.edu.vallegrande.demo_aaa_pattern;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Pruebas automatizadas del microservicio simulado (API JSONPlaceholder).
 * JUnit 5 + HttpClient (JDK). Valida GET, POST y manejo de error 404.
 */
public class MicroservicesTest {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    private static HttpClient client;
    private static ObjectMapper jsonMapper;

    // @BeforeAll: se ejecuta una vez antes de todos los tests (configuración común).
    @BeforeAll
    static void setUp() {
        client = HttpClient.newBuilder().build();
        jsonMapper = new ObjectMapper();
    }

    // Prueba 1: consulta de datos (GET). Código 200, datos válidos en el JSON.
    @Test
    @DisplayName("GET /users/1 - Validar status 200, name no nulo e id = 1")
    void shouldGetUserByIdSuccessfully() throws Exception {
        // GIVEN: petición GET al recurso /users/1
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/users/1"))
                .GET()
                .build();
        // WHEN: enviamos la petición
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        // THEN: código 200, id = 1 y name presente
        assertEquals(200, response.statusCode());
        JsonNode body = jsonMapper.readTree(response.body());
        assertEquals(1, body.get("id").asInt());
        assertNotNull(body.get("name").asText());
    }

    // Prueba 2: creación de recurso (POST). Código 201 y recurso con id generado.
    @Test
    @DisplayName("POST /posts - Crear post y validar status 201 e id generado")
    void shouldCreatePostSuccessfully() throws Exception {
        // GIVEN: body JSON (title, body, userId)
        String bodyJson = """
                {"title":"Mi título de prueba","body":"Contenido del post","userId":1}
                """;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/posts"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(bodyJson))
                .build();
        // WHEN: enviamos el POST
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        // THEN: 201 Created y respuesta con id
        assertEquals(201, response.statusCode());
        JsonNode body = jsonMapper.readTree(response.body());
        assertNotNull(body.get("id"));
    }

    // Prueba 3: manejo de error. Recurso inexistente debe devolver 404.
    @Test
    @DisplayName("GET /posts/9999 - Validar recurso inexistente con status 404")
    void shouldReturnNotFoundForNonExistingPost() throws Exception {
        // GIVEN: petición a un recurso que no existe
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/posts/9999"))
                .GET()
                .build();
        // WHEN: enviamos la petición
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        // THEN: código 404 Not Found
        assertEquals(404, response.statusCode());
    }
}
