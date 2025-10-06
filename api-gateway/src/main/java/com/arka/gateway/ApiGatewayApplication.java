package com.arka.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {
    "com.arka.gateway",          // el paquete del gateway
    "com.arka.security.service", // donde está JwtService
    "com.arka.security.config",  // si tienes clases de configuración o filtros comunes
    "com.arka.security.domain"   // para entidades o modelos compartidos
})
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
