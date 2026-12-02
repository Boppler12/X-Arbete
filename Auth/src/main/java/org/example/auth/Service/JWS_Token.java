package org.example.auth.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

@Service
public class JWS_Token {

    private final SecretKey key;

    public JWS_Token(@Value("${jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // Skapar en ny token för user som har loggat in
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600000))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // NEW: Creates a short-lived token that Auth sends when it calls Accounts'
    // internal endpoints (e.g. GET /internal/accounts/by-email).
    // The "roles" claim = ["INTERNAL_SERVICE"] gives the caller ROLE_INTERNAL_SERVICE in Accounts.
    // Only valid for 60 seconds, so a leaked token is useless quickly.
    // Usage: header "Authorization: Bearer " + generateServiceToken()
    public String generateServiceToken() {
        return Jwts.builder()
                .setSubject("auth-service")                        // who is calling
                .claim("roles", List.of("INTERNAL_SERVICE"))       // what it is allowed to do
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 60_000))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    //Kontrollerar om token är giltig och inte manipularad
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    // tar infomation från toke för at att ge användarenanet från databasen??
    public String getUsernameFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
