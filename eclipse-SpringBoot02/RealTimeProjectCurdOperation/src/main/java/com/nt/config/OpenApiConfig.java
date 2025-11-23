package com.nt.config;


	import java.util.List;

import org.springframework.boot.autoconfigure.integration.IntegrationProperties.RSocket.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

	@Configuration
	public class OpenApiConfig {

	    @Bean
	    public OpenAPI accountOpenAPI() {
	        final String securitySchemeName = "BearerAuth";

	        // Define servers (environments)
	        Server local = new Server().url("http://localhost:8080/account/").description("Local");
	        Server dev = new Server().url("http://10.80.14.27:8080/account/").description("Dev");
	        Server uat = new Server().url("http://uat:8080/account/").description("UAT");

	        // Compose OpenAPI object
	        return new OpenAPI()
	       
	                // Basic API information (title, description, version)
	                .info(new Info().title("Account API").description("Account Service API Documentation").version("1.0.0"))
	                // Add server list so Swagger UI can switch environments
	                .servers(List.of(local, dev, uat))
	                // Add security scheme components (Bearer JWT)
	                .components(new Components()
	                        .addSecuritySchemes(securitySchemeName,
	                                new SecurityScheme()
	                                        .name(securitySchemeName)
	                                        .type(SecurityScheme.Type.HTTP)
	                                        .scheme("bearer")
	                                        .bearerFormat("JWT")
	                        )
	                )
	                // Require the security scheme globally for the API
	                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName));
	    }
	}


}
