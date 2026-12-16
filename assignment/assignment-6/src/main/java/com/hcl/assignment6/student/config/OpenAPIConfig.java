package com.hcl.assignment6.student.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI studentManagementAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student Management REST API")
                        .description("REST API for creating, retrieving, updating and deleting student records.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Student Management API")));
    }
}
