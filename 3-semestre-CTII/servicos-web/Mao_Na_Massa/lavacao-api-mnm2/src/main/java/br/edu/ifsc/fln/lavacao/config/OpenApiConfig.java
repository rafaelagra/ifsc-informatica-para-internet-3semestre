// Pacote de configurações gerais
package br.edu.ifsc.fln.lavacao.config;

// Classes do modelo OpenAPI (o "padrão internacional" de documentação de APIs REST)
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
// Anotações de configuração do Spring
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Configura a "capa" da documentação Swagger e o botão de login (Authorize)
@Configuration
public class OpenApiConfig {

    // Nome interno do esquema de segurança (usado duas vezes abaixo, por isso virou constante)
    private static final String ESQUEMA_BASIC = "basicAuth";

    // Fabrica o objeto que descreve a API inteira
    @Bean
    public OpenAPI lavacaoOpenAPI() {
        // Cria a descrição da API
        return new OpenAPI()
                // Informações da "capa": título, versão, descrição e contato
                .info(new Info()
                        .title("Lavação API")
                        .version("2.0.0")
                        .description("API REST para gestão de clientes, veículos, marcas, modelos e cores "
                                + "de uma lavação. Mão na Massa 2 - Serviços Web - IFSC.")
                        .contact(new Contact().name("Rafael Agra")))
                // Declara que a API usa autenticação HTTP Basic (usuário e senha)
                .components(new Components()
                        .addSecuritySchemes(ESQUEMA_BASIC, new SecurityScheme()
                                // Tipo HTTP...
                                .type(SecurityScheme.Type.HTTP)
                                // ...no esquema "basic"
                                .scheme("basic")))
                // Aplica essa autenticação a todos os endpoints na página do Swagger.
                // Resultado: aparece o botão "Authorize" para digitar usuário e senha.
                .addSecurityItem(new SecurityRequirement().addList(ESQUEMA_BASIC));
    }
}
