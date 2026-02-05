package examples.mobilemk.config;

import examples.mobilemk.entity.User;
import examples.mobilemk.entity.UserRole;
import examples.mobilemk.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Seeds initial users (admin + demo user) into the in-memory H2 database
 * so that the credentials documented in README actually work.
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initUsers() {
        return args -> {
            // Create default admin if not present
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = User.builder()
                        .username("admin")
                        .email("admin@example.com")
                        .password(passwordEncoder.encode("admin123"))
                        .role(UserRole.ADMIN)
                        .enabled(true)
                        .build();
                userRepository.save(admin);
                log.info("Created default ADMIN user: username='admin', password='admin123'");
            }

            // Create default regular user if not present
            if (userRepository.findByUsername("ledianmusliu").isEmpty()) {
                User user = User.builder()
                        .username("ledianmusliu")
                        .email("ledianmusliu@example.com")
                        .password(passwordEncoder.encode("password123"))
                        .role(UserRole.USER)
                        .enabled(true)
                        .build();
                userRepository.save(user);
                log.info("Created default USER: username='ledianmusliu', password='password123'");
            }
        };
    }
}
