package com.chirag.aiauditor.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("EU AI Act Compliance Auditor API")
                        .version("1.0.0")
                        .description("""
                                Open-source REST API for auditing ML models against EU AI Act requirements.
                                
                                Features:
                                - Register ML model metadata (training data, performance metrics, fairness metrics)
                                - Automated risk tier classification (Unacceptable, High, Limited, Minimal)
                                - Fairness assessment using disparate impact analysis (80% rule)
                                - Compliance report generation
                                """)
                        .contact(new Contact()
                                .name("Chirag Vajpayee")
                                .email("contact.chirag2001@gmail.com")
                                .url("https://github.com/chiragvajpayee"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT"))
                );
    }
}
