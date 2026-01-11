package com.talsangi.kirranna.gateway.routes;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.*;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;

@Configuration
public class Routes {

    @Bean
    public RouterFunction<ServerResponse> productServiceRoute() {
        return route("product_service")
                .route(RequestPredicates.path("/api/product/**"), http())
                .before(uri("http://localhost:8080"))
                .build()
                .and(route("product_service_swagger")
                    .route(RequestPredicates.path("/aggregate/product-service/api-docs"), http())
                    .before(setPath("/api-docs"))
                    .before(uri("http://localhost:8080"))
                    .build());
    }

    @Bean
    public RouterFunction<ServerResponse> orderServiceRoute() {
        return route("order_service")
                .route(RequestPredicates.path("/api/order/**"), http())
                .before(uri("http://localhost:8081"))
                .build()
                .and(route("order_service_swagger")
                        .route(RequestPredicates.path("/aggregate/order-service/api-docs"), http())
                        .before(setPath("/api-docs"))
                        .before(uri("http://localhost:8081"))
                        .build());
    }

    @Bean
    public RouterFunction<ServerResponse> inventoryServiceRoute() {
        return route("inventory_service")
                .route(RequestPredicates.path("/api/inventory/**"), http())
                .before(uri("http://localhost:8082"))
                .build()
                .and(route("inventory_service_swagger")
                        .route(RequestPredicates.path("/aggregate/inventory-service/api-docs"), http())
                        .before(setPath("/api-docs"))
                        .before(uri("http://localhost:8082"))
                        .build());
    }
}
