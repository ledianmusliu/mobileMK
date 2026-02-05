package examples.mobilemk.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Value("${app.upload.dir:uploads/car-images}")
    private String uploadDir;

    private final UserDetailsService userDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        // Use the constructor that accepts UserDetailsService
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
        try {
            return config.getAuthenticationManager();
        } catch (Exception e) {
            // Convert to unchecked to keep signature simple for most environments
            throw new IllegalStateException("Failed to create AuthenticationManager", e);
        }
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        try {
            http
                    .authenticationProvider(authenticationProvider())
                    .authorizeHttpRequests(authorize -> authorize
                            // Public endpoints - anyone can view cars
                            .requestMatchers("/", "/home", "/index").permitAll()
                            .requestMatchers("/register", "/login").permitAll()
                            .requestMatchers("/api/cars/**").permitAll()
                            .requestMatchers("/search").permitAll()  // Search cars - public
                            .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                            .requestMatchers("/" + uploadDir + "/**").permitAll()

                            // Admin endpoints
                            .requestMatchers("/admin/**").hasRole("ADMIN")

                            // User/Admin endpoints (both can manage their own cars)
                            // These specific rules must come BEFORE the general /car/** rule
                            .requestMatchers("/car/add", "/car/edit/**", "/car/delete/**")
                                .hasAnyRole("USER", "ADMIN")
                            .requestMatchers("/my-cars", "/my-profile")
                                .hasAnyRole("USER", "ADMIN")

                            // Public car viewing - anyone can browse and view car details
                            // Note: /car/add, /car/edit/**, /car/delete/** are already restricted above
                            .requestMatchers("/car", "/car/**").permitAll()

                            // Any other request requires authentication
                            .anyRequest().authenticated()
                    )
                    .formLogin(form -> form
                            .loginPage("/login")
                            .loginProcessingUrl("/login")
                            .defaultSuccessUrl("/", true)
                            .failureUrl("/login?error=true")
                            .permitAll()
                    )
                    .logout(logout -> logout
                            .logoutUrl("/logout")
                            .logoutSuccessUrl("/")
                            .permitAll()
                    )
                    .exceptionHandling(handling -> handling
                            .accessDeniedPage("/access-denied")
                    );

            return http.build();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to build security filter chain", e);
        }
    }
}
