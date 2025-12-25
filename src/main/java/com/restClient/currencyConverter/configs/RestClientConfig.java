package com.restClient.currencyConverter.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import static org.springframework.http.HttpHeaders.CONTENT_TYPE;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Configuration
public class RestClientConfig {

    @Value("${currency.api.base-url}")
    private String BASE_URL;

    @Value("${currency.api.key}")
    private String API_KEY;

    @Bean
    public RestClient restClient()
    {
        return RestClient.builder()
                .baseUrl(BASE_URL)
                .build();

    }
}
