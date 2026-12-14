package org.example.annons;

import org.example.CommonSecurity.SharedSecurityConfig.ForbiddenHandler;
import org.example.CommonSecurity.SharedSecurityConfig.JwtConfig;
import org.example.CommonSecurity.SharedSecurityConfig.UnAuthorizedError;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import({
        JwtConfig.class,
        UnAuthorizedError.class,
        ForbiddenHandler.class
})
public class AnnonsApplication {

    public static void main(String[] args) {
        SpringApplication.run(AnnonsApplication.class, args);
    }

}
