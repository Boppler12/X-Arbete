package org.example.accounts.config;

import org.example.CommonSecurity.SharedSecurityConfig.ForbiddenHandler;
import org.example.CommonSecurity.SharedSecurityConfig.UnAuthorizedError;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    // NEW: Checks incoming "Authorization: Bearer <token>" headers.
    // Uses the same secret (JWT_SECRET) that Auth signs its tokens with (HS256),
    // so only tokens created by Auth are accepted. Wrong signature or expired token -> 401.
    @Bean
    public JwtDecoder jwtDecoder(@Value("${jwt.secret}") String secret) {
        SecretKeySpec key = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        return NimbusJwtDecoder.withSecretKey(key).macAlgorithm(MacAlgorithm.HS256).build();
    }

    // NEW: Turns the token's "roles" claim into Spring Security authorities.
    // A token with roles = ["INTERNAL_SERVICE"] becomes ROLE_INTERNAL_SERVICE,
    // which is what hasRole("INTERNAL_SERVICE") below checks for.
    // Normal user tokens have no "roles" claim, so they never get this role.
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter roles = new JwtGrantedAuthoritiesConverter();
        roles.setAuthoritiesClaimName("roles"); // read roles from the "roles" claim
        roles.setAuthorityPrefix("ROLE_");     // hasRole() expects the ROLE_ prefix
        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(roles);
        return converter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            UnAuthorizedError unAuthorizedError,
            ForbiddenHandler forbiddenHandler,
            JwtAuthenticationConverter jwtAuthenticationConverter
    ) throws Exception {
        http.csrf(csrf -> csrf.disable())
                // NEW: No server-side sessions; every request must bring its own JWT.
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(unAuthorizedError)
                        .accessDeniedHandler(forbiddenHandler)
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/buyers/create").permitAll()
                        // Still protected: only service tokens from Auth (ROLE_INTERNAL_SERVICE) get in.
                        .requestMatchers(HttpMethod.GET, "/internal/accounts/by-email").hasRole("INTERNAL_SERVICE")
                        .anyRequest().authenticated()
                )
                // NEW: Makes Accounts a JWT resource server. This is the login step that was
                // missing before: without it no request could ever be authenticated or get a role.
                // It uses jwtDecoder + jwtAuthenticationConverter above, and sends bad/missing
                // tokens to our shared UnAuthorizedError handler (same 401 JSON as before).
                .oauth2ResourceServer(oauth -> oauth
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter))
                        .authenticationEntryPoint(unAuthorizedError)
                );

        return http.build();
    }
}
