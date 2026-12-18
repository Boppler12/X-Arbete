package org.example.bff;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final RestClient restClient;
    private final JwtService jwtService;

    public AuthController(
            JwtService jwtService,
            @Value("${services.auth.url}") String authServiceUrl
    ) {
        this.jwtService = jwtService;
        this.restClient = RestClient.builder()
                .baseUrl(authServiceUrl)
                .build();
    }

    // Logga in (Anropar Auth Service)
    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody Object credentials) {
        return restClient.post()
                .uri("/auth/login")
                .body(credentials)
                .retrieve()
                .toEntity(Object.class);
    }

    // Skapa användare (Anropar User Service)
    @PostMapping("/users")
    public ResponseEntity<Object> createUser(@RequestBody Object user) {
        return restClient.post()
                .uri("http://localhost:8083/users")
                .body(user)
                .retrieve()
                .toEntity(Object.class);
    }

    // Skicka meddelande (Anropar Message Service med JWT-krav)
    @PostMapping("/messages")
    public ResponseEntity<Object> forwardMessage(
            @RequestBody Object message,
            @RequestHeader(value = "Authorization", required = false) String token
    ) {
        if (token == null || !token.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ogiltig eller saknar token");
        }

        String jwt = token.substring(7);

        if (!jwtService.validateToken(jwt)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ogiltig eller saknar token");
        }

        return restClient.post()
                .uri("http://localhost:8082/message/send")
                .header("Authorization", token)
                .body(message)
                .retrieve()
                .toEntity(Object.class);
    }

    // Hämta meddelanden (Anropar Message Service med JWT-krav)
    @GetMapping("/messages")
    public ResponseEntity<Object> getMessages(@RequestHeader("Authorization") String token) {
        String jwt = token.startsWith("Bearer ") ? token.substring(7) : token;

        if (!jwtService.validateToken(jwt)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ogiltig eller saknar token");
        }

        return restClient.get()
                .uri("http://localhost:8082/message/history")
                .header("Authorization", "Bearer " + jwt)
                .retrieve()
                .toEntity(Object.class);
    }
}