package com.tuorg.cursos.configuracion;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Gestión de Cursos Online API")
                        .version("1.0.0")
                        .description("API REST para gestión de cursos online gratuitos. " +
                                   "Desarrollado como proyecto académico para el curso de Desarrollo Web Integrado.")
                        .contact(new Contact()
                                .name("Equipo de Desarrollo")
                                .email("desarrollo@tuorg.com")
                                .url("https://github.com/tu-usuario/sistema-cursos-online"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}