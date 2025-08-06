package rutas;

import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.eclipse.microprofile.config.inject.ConfigProperty;


@RegisterForReflection
@ApplicationScoped
public class RutaInicial extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        from("direct:rutaInicial")
                .process(exchange -> {
                    String mensaje = exchange.getIn().getHeader("message").toString();
                    String mensajeMayuscula = mensaje.toUpperCase();
                    exchange.getIn().setBody(mensajeMayuscula);
                }) // Convierte el mensaje a mayúsculas
                .log("Transformación: ${body}") // Muestra el resultado en el log
                .setBody(simple("El mensaje transformado es: ${body}"))
                .end();
    }
}
