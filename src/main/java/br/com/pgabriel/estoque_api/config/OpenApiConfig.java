
package br.com.pgabriel.estoque_api.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI estoqueOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Estoque API")
                        .description("""
                                API REST para gerenciamento de produtos,
                                controle de estoque e registro de movimentações.

                                A API permite cadastrar usuários, autenticar
                                através de JWT e gerenciar operações de estoque.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Pablo Gabriel")
                                .email("pablogabriel1941@gmail.com")
                                .url("www.pgabriel.com.br")
                        )
                )
                .components(new Components()
                        .addSecuritySchemes(
                                "bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Informe o token JWT gerado pelo endpoint de login.")
                        )
                );
    }
}
