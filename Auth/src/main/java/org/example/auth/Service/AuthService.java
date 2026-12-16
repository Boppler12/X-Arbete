package org.example.auth.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class AuthService {

    private final JWS_Token jwsToken;
    private final PasswordEncoder passwordEncoder;
    private final RestClient restClient;

    public AuthService(
            JWS_Token jwsToken,
            PasswordEncoder passwordEncoder,
            @Value("${services.accounts.url}") String accountsUrl
    ) {
        this.jwsToken = jwsToken;
        this.passwordEncoder = passwordEncoder;
        this.restClient = RestClient.builder().baseUrl(accountsUrl).build();
    }

    // Svaret från Accounts GET /internal/accounts/by-email (InternalAccountResponse)
    private record AccountDto(String email, String passwordHash) {}

    // Hämtar kontot från Accounts (med intern service-token) och jämför lösenordet mot BCrypt-hashen.
    // username = kontots e-post.
    public String authenticate(String username, String password) {
        try {
            AccountDto account = restClient.get()
                    .uri(uri -> uri.path("/internal/accounts/by-email")
                            .queryParam("email", "{username}")
                            .build(username))
                    .header("Authorization", "Bearer " + jwsToken.generateServiceToken())
                    .retrieve()
                    .body(AccountDto.class);

            if (account == null
                    || account.email() == null
                    || account.passwordHash() == null
                    || !passwordEncoder.matches(password, account.passwordHash())) {
                return null;
            }

            return account.email();
        } catch (RestClientException e) {
            // 404 (kontot finns inte), 401/403 (service-token nekad) eller Accounts nere: neka inloggning
            return null;
        }
    }
}