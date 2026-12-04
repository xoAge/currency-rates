package io.github.xoage.rates.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openApi() {
        return new OpenAPI().info(new Info()
                .title("Currency Rates API")
                .description("Курсы валют ЦБ РФ и конвертация между любыми валютами через рубль")
                .version("0.0.1"));
    }
}
