package com.example.apigateway.config;

import com.example.apigateway.filter.AuthorizationHeaderFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Autowired
    AuthorizationHeaderFilter authorizationHeaderFilter;

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("user-service", r -> r
                        .path("/user-service/**")
                        .filters(f -> f
                                .stripPrefix(1)
                                .filter(authorizationHeaderFilter.apply(new AuthorizationHeaderFilter.Config())))
                        .uri("lb://user-service"))
                .route("board-service", r -> r
                        .path("/board-service/**")
                        .filters(f -> f
                                .stripPrefix(1)
                                .filter(authorizationHeaderFilter.apply(new AuthorizationHeaderFilter.Config())))
                        .uri("lb://board-service"))
                .route("calendar-service", r -> r
                        .path("/calendar-service/**")
                        .filters(f -> f
                                .stripPrefix(1)
                                .filter(authorizationHeaderFilter.apply(new AuthorizationHeaderFilter.Config())))
                        .uri("lb://calendar-service"))
                .route("dashboard-service", r -> r
                        .path("/dashboard-service/**")
                        .filters(f -> f
                                .stripPrefix(1)
                                .filter(authorizationHeaderFilter.apply(new AuthorizationHeaderFilter.Config())))
                        .uri("lb://dashboard-service"))
                .route("work-service", r -> r
                        .path("/work-service/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("http://work-service:3000"))
                .route("chat-service", r -> r
                        .path("/chat-service/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("http://chat-service:3001"))
                .build();
    }
}

