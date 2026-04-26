package com.abdessalem.apigatewayghodbeny;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;


@EnableDiscoveryClient
//@CrossOrigin("*")
@SpringBootApplication
//@EnableAspectJAutoProxy
//@ComponentScan(basePackages = {"com.abdessalem.apigatewayghodbeny","com.abdessalem.apigatewayghodbeny.CorsCongiguration"})
public class ApiGatewayGhodbenyApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayGhodbenyApplication.class, args);
    }
    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder){
        return builder.routes()
                .route("ContratAssurance", r -> r.path("/demandes/**")
                        .uri("lb://ContratAssurance")
                )
                .route("user", r->r.path("/user/**")
                     .uri("lb://user")
                )
                .build();
    }
}
