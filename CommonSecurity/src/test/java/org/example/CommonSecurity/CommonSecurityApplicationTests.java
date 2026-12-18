package org.example.CommonSecurity;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "jwt.secret=test-secret-som-ar-minst-32-tecken-lang")
class CommonSecurityApplicationTests {

    @Test
    void contextLoads() {
    }

}
