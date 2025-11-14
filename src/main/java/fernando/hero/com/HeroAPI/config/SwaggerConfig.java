package fernando.hero.com.HeroAPI.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hero API")
                        .version("1.0")
                        .description("API para gerenciamento de herois - Desafio DIO")
                        .contact(new Contact()
                                .name("Fernando")
                                .email("fernando@example.com")));
    }
}