package com.arka.security.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Configuración de auto-configuración para el módulo de seguridad ARKA
 */
@Configuration
@ComponentScan(basePackages = {
    "com.arka.security.service",
    "com.arka.security.config"
})
@EntityScan(basePackages = "com.arka.security.domain.model")
@EnableR2dbcRepositories(basePackages = "com.arka.security.domain.repository")
public class ArkaSecurityAutoConfiguration {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
