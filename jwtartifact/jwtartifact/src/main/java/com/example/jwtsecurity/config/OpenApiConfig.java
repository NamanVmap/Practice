package com.example.jwtsecurity.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        SecurityScheme jwtScheme = new SecurityScheme()
                .name("Authorization")
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT");

        return new OpenAPI()



                .info(new Info()
                        .title("JWT Security API")
                        .description("Spring Boot JWT Role-Based Authorization")
                        .version("1.0"))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", jwtScheme))
                .addSecurityItem(
                        new SecurityRequirement().addList("bearerAuth")
                );
    }
}
