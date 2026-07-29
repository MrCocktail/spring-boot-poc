package com.example.oniapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Désactiver CSRF (indispensable pour les API REST / JWT)
            .csrf(AbstractHttpConfigurer::disable)
            
            // 2. Définir les règles d'accès aux URLs
            .authorizeHttpRequests(auth -> auth
                // Autoriser l'accès public à tes endpoints d'API (ou /api/**)
                .requestMatchers("/api/employees/**", "/api/users/**", "/api/auth/**").permitAll()
                // Tout le reste nécessite une authentification
                .anyRequest().authenticated()
            )
            
            // 3. Gestion de session Stateless (pas de session HTTP car on est en JWT)
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

        return http.build();
    }
}