
package com.hackathon.cms.content.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI contentServiceOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("CMS Content Service API")
                        .description(
                                "REST API documentation for the Blog and Content Publishing Platform. "
                                        + "Provides post management, category management, tag management, "
                                        + "editorial review and scheduled publishing."
                        )
                        .version("1.0.0"));
    }
}
