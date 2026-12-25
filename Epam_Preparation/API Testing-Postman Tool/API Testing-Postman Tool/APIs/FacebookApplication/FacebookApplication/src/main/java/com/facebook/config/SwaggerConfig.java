package com.facebook.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Facebook Register API")
                        .description("CRUD APIs for Facebook User Registration")
                        .version("1.0")
                        .contact(new Contact()
                                .name("SoftTech Classes")
                                .email("support@facebook.com")));
    }
}
