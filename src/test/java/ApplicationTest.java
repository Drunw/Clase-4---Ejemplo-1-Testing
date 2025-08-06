package rutas;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;

@QuarkusTest
public class ApplicationTest {

    @Test
    public void testHelloEndpoint() {
        // Realiza una petición GET a /hello/{message}
        given()
                .pathParam("message", "hola mundo") // Paso un mensaje
                .when()
                .get("/hello/{message}") // Accede al endpoint
                .then()
                .statusCode(200) // Verifica que la respuesta sea 200 OK
                .body(containsString("El mensaje transformado es: HOLA MUNDO")); // Verifica que el mensaje esté transformado
    }

}
