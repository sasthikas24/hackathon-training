
package com.hcl.books.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI booksOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Books REST API")
                        .description("""
                                REST API for managing a collection of books.
                                Supports retrieving, creating, updating,
                                deleting and searching books.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Books API Support")
                                .email("support@booksapi.com")));
    }
}
