package com.example.admin.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("VueBoot-Admin API")
                        .description("后端管理系统API接口文档")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Admin")
                                .email("admin@example.com")));
    }
}
