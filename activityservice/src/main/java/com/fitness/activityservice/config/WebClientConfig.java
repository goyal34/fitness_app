package com.fitness.activityservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean
    public WebClient userServiceWebClient(
            WebClient.Builder webClientBuilder,
            @Value("${services.user-url:${USER_SERVICE_URL:http://USER-SERVICE}}") String userServiceUrl) {
        return webClientBuilder
                .baseUrl(userServiceUrl)
                .build();
    }
}
