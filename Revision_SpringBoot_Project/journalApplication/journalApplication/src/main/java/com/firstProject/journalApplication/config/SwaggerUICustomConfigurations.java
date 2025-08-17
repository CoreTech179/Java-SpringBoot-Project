package com.firstProject.journalApplication.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class SwaggerUICustomConfigurations {

    @Bean
    public OpenAPI customConfiguration(){
        return new OpenAPI().info(
                new Info().title("Journal App API's") // To set the title of the UI we set like this
                        .description("created by using java-spring-boot") // To set the description of the UI we set like this
        )
                .servers(Arrays.asList(new Server().url("http://localhost:8080/journalApp").description("local-machine"),
                        new Server().url("http://localhost:8081/journalApp").description("maybe-production-server"))
                ) // We can add multiple servers like this
                .addSecurityItem(new SecurityRequirement().addList("BearerAuthentication")) // We are adding a security requirement to our API.(i.e. This API needs BearerAuthentication to access any authenticated endPoints)
                .components(
//                        Here we are adding the definition of our security scheme (i.e. BearerAuthentication)
                        new Components().addSecuritySchemes(
//                                .addSecuritySchemes means --> Here we are defining what "BearerAuthentication" means.
                        "BearerAuthentication", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP) // .type(SecurityScheme.Type.HTTP) → It says that we are using an HTTP authentication.
                                .scheme("Bearer") // .scheme("Bearer") means → the authentication will be done through Bearer tokens only.
                                .bearerFormat("JWT") // The tokens will be in JWT format.
                                .in(SecurityScheme.In.HEADER) // The token should be sent in the HTTP header ( We can also see it if we go to the Postman & visit the Header tab)
                                .name("Authorization") // The header name is "Authorization"
                ));

    }

}
