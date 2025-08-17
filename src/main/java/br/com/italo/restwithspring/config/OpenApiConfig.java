package br.com.italo.restwithspring.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    // GERENCIA O SWAGGER DA APLICAÇÃO
    // http://localhost:8080/swagger-ui/index.html
    @Bean
    OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new io.swagger.v3.oas.models.info.Info()
                        .title("RESTful API with Spring Boot and Swagger")
                        .description("This is a RESTful API with Spring Boot and Swagger")
                        .version("v1")
                        .termsOfService("http://swagger.io/terms/")
                        .license(new io.swagger.v3.oas.models.info.License().name("Apache 2.0").url("http://springdoc.org")));
    }
}
