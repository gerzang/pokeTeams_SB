package com.poketeams.backend.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class PokeRestClientConfig {

    @Bean
    public RestClient pokeRestClient(RestClient.Builder builder,
                                     @Value("${app.pokeapi.base-url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }
}
