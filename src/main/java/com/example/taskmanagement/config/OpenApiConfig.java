package com.example.taskmanagement.config;

import io.swagger.v3.oas.models.Components;

import io.swagger.v3.oas.models.OpenAPI;

import io.swagger.v3.oas.models.info.Info;

import io.swagger.v3.oas.models.security.SecurityRequirement;

import io.swagger.v3.oas.models.security.SecurityScheme;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        // JWT scheme名
        final String securitySchemeName =
                "bearerAuth";

        return new OpenAPI()

                // API情報
                .info(

                        new Info()

                                .title(
                                        "Task Management API"
                                )

                                .version("1.0")

                                .description(
                                        "Task管理API"
                                )
                )

                // JWT設定
                .addSecurityItem(

                        new SecurityRequirement()

                                .addList(
                                        securitySchemeName
                                )
                )

                // Bearer Token設定
                .components(

                        new Components()

                                .addSecuritySchemes(

                                        securitySchemeName,

                                        new SecurityScheme()

                                                .name(
                                                        securitySchemeName
                                                )

                                                .type(
                                                        SecurityScheme.Type.HTTP
                                                )

                                                .scheme(
                                                        "bearer"
                                                )

                                                .bearerFormat(
                                                        "JWT"
                                                )
                                )
                );
    }
}