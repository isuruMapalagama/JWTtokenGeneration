package learning.demosecurity.config;

import learning.demosecurity.model.AppUser;
import learning.demosecurity.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(UserRepository repo, PasswordEncoder encoder){
        return args -> {
            repo.findByUsername("user").orElseGet(() -> {
                AppUser u = new AppUser();
                u.setUsername("user");
                u.setPassword(encoder.encode("password"));
                u.setRole("ROLE_USER");
                return repo.save(u);
            });
        };
    }
}
