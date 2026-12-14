package org.example.bff;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final RestClient restClient;
    private final JwtService jwtService;

    public AuthController(JwtService jwtService){
        this.jwtService = jwtService;
        this.restClient = RestClient.builder().build();
    }
    //Logga in (Anropar Auth Service)
    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody Object credentials) {
        return restClient.post()
                .uri("http://localhost:8081/auth/login")
                .body(credentials)
                .retrieve()
                .onStatus(Status->true,(req,res)->{})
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

    //  Skicka meddelande (Anropar Message Service med JWT-krav)
    @PostMapping("/messages")
    public ResponseEntity<Object> forwardMessage(@RequestBody Object message, @RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || !token.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ogiltig eller saknar token");
        }
        String jwt = token.substring(7);

        if (!jwtService.validateToken(jwt)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ogiltig eller saknar token");
        }

        return restClient.post()
                .uri("http://localhost:8082/message/send")
                .header("Authorization", token) // skicka vidare användarens JWT
                .body(message)
                .retrieve()
                .toEntity(Object.class);
    }

    //Hämta meddelanden (Anropar Message Service med JWT-krav)
    @GetMapping("/messages")
    public ResponseEntity<Object> getMessages(@RequestHeader("Authorization") String token) {
        String jwt = token.startsWith("Bearer ") ? token.substring(7) : token;

        if (!jwtService.validateToken(jwt)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ogiltig eller saknar token");
        }

        return restClient.get()
                .uri("http://localhost:8082/message/history") // Vi behöver lägga till denna i Message Service också
                .header("Authorization", "Bearer " + jwt) // skicka vidare användarens JWT
                .retrieve()
                .toEntity(Object.class);
    }

}