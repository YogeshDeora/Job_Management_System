package com.jobmanagement.apcproject;

import com.jobmanagement.apcproject.service.imp.UserDetailsServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// IMPORTANT: Use your dedicated UserDetailsService implementation
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder; // Use the generic interface
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Defines the main security rules, including role-based authorization and authentication methods.
     */
    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:5173"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration); // Apply to all paths
        return source;
    }
    @Bean
    public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception {
        http
                // Disable CSRF for simpler API testing (adjust for production web apps)
                .cors(Customizer.withDefaults())
                .csrf(obj -> obj.disable())

                // --- AUTHORIZATION APPLIED (Role-based access) ---
                .authorizeHttpRequests(auth -> auth

                        .anyRequest().authenticated()

                )

                // ENABLE Default Form Login
                .formLogin(Customizer.withDefaults())

                // ENABLE HTTP Basic Auth
                .httpBasic(Customizer.withDefaults())

                // Keep OAuth2 Login (if you intend to use it)
                // Note: Ensure /users is accessible to authenticated users
                .oauth2Login(oauth -> oauth
                        .defaultSuccessUrl("/users", false)
                )

                // Configure Logout
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        // Redirect to /login after successful logout
                        .logoutSuccessUrl("/login")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                );

        return http.build();
    }

    // -------------------------------------------------------------------

    /**
     * Provides the BCryptPasswordEncoder bean for secure password hashing.
     * Passwords stored in the database MUST be BCrypt hashed.
     */
    @Bean
    public PasswordEncoder passwordEncoder() { // Use generic PasswordEncoder interface
        // This is deprecated and insecure. Use ONLY for local development with plain text passwords.
        return NoOpPasswordEncoder.getInstance();
    }

    // -------------------------------------------------------------------

    /**
     * Wires the custom service that fetches user details (username, password, roles) from the database.
     * Replaces the old InMemoryUserDetailsManager.
     */
    @Bean
    public UserDetailsService userDetailsService(UserDetailsServiceImpl UserDetailsServiceImpl) {
        return UserDetailsServiceImpl;
    }

    // -------------------------------------------------------------------

    /**
     * Creates the AuthenticationManager responsible for validating login credentials.
     * It connects the UserDetailsService (to find the user) and the PasswordEncoder (to check the password).
     */
    @Bean
    public AuthenticationManager authenticationManager(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        // 1. Create the DaoAuthenticationProvider
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();

        // 2. Tell the provider where to fetch user data and how to validate passwords
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);

        // 3. Return the ProviderManager (implementation of AuthenticationManager)
        return new ProviderManager(provider);
    }
}