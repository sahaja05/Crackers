package com.jkcrackers.jkcrackers.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

/**
 * This class is responsible for configuring OpenAPI specifications and settings
 * to enable API documentation and related features in the application
 */
@Configuration
public class OpenApiConfiguration {

    /**
     * Configures the OpenAPI documentation for the application.
     * @return an OpenAPI instance with the configurations
     */
    @Bean
    public OpenAPI apiDocumentConfiguration() {
        Server server = new Server();
        server.url("http://localhost:5000");

        return new OpenAPI().servers(List.of(server));
    }
}
