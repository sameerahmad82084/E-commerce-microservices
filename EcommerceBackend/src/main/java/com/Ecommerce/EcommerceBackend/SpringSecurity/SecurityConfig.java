package com.Ecommerce.EcommerceBackend.SpringSecurity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((authorize) -> authorize
                        .requestMatchers(HttpMethod.POST, "/Products/create").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/Products/update").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/Products/Delete").hasRole("ADMIN")

                        // Category APIs
                        .requestMatchers(HttpMethod.POST, "/Categories/createCategory").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/Categories/modifyCategory").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/Categories/categoryRemove").hasRole("ADMIN")

                        // GET APIs public
                        .requestMatchers(HttpMethod.GET, "/Products/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/Categories/**").permitAll()

                )
             .oauth2ResourceServer((oauth2) -> oauth2.jwt(Customizer.withDefaults())).
                oauth2ResourceServer(oauth2->oauth2
                        .jwt(jwt->jwt.jwtAuthenticationConverter(new CustomJwtAuthenticationConverter())));
        return http.build();
    }
}
