package org.example.annons.config;

import org.example.CommonSecurity.SharedSecurityConfig.ForbiddenHandler;
import org.example.CommonSecurity.SharedSecurityConfig.UnAuthorizedError;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            UnAuthorizedError unAuthorizedError,
            ForbiddenHandler forbiddenHandler,
            JwtAuthenticationConverter jwtAuthenticationConverter
    ) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(unAuthorizedError)
                        .accessDeniedHandler(forbiddenHandler)
                )
                .authorizeHttpRequests(auth -> auth
                        // Läsa annonser är publikt
                        .requestMatchers(HttpMethod.GET, "/api/annonser", "/api/annonser/**").permitAll()
                        // Springs felsida, annars blir t.ex. 404 på publika GET till 401
                        .requestMatchers("/error").permitAll()
                        // Skapa / uppdatera / arkivera kräver giltig token
                        .anyRequest().authenticated()
                )
                // Läser "Authorization: Bearer <token>" och validerar JWT (se JwtConfig i CommonSecurity)
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter))
                        .authenticationEntryPoint(unAuthorizedError)
                );

        return http.build();
    }
}
