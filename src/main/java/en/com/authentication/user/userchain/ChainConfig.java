package en.com.authentication.user.userchain;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChainConfig {

    @Bean
    UserChain chain() {
        return new NameChain(new EmailChain(new PasswordChain()));
    }
    
}
