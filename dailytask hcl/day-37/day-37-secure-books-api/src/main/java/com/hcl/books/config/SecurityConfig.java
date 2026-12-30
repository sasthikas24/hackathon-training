package com.hcl.books.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcl.books.dto.ErrorResponse;
import com.hcl.books.model.AppUser;
import com.hcl.books.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import java.time.LocalDateTime;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http,
                                             ObjectMapper objectMapper) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/register", "/swagger-ui/**",
                        "/swagger-ui.html", "/v3/api-docs/**", "/h2-console/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/books", "/api/books/**")
                        .hasAnyRole("USER", "ADMIN")
                .requestMatchers("/api/books", "/api/books/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .httpBasic(basic -> basic.authenticationEntryPoint((request, response, exception) -> {
                response.setStatus(401);
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                objectMapper.writeValue(response.getOutputStream(), new ErrorResponse(
                        401, "Unauthorized",
                        "Authentication is required or credentials are invalid",
                        LocalDateTime.now()));
            }))
            .exceptionHandling(exceptions -> exceptions.accessDeniedHandler(
                (request, response, exception) -> {
                    response.setStatus(403);
                    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                    objectMapper.writeValue(response.getOutputStream(), new ErrorResponse(
                            403, "Forbidden",
                            "You do not have permission to access this resource",
                            LocalDateTime.now()));
                }
            ));

        return http.build();
    }

    @Bean
    CommandLineRunner createDefaultUsers(AppUserRepository repository,
                                         PasswordEncoder encoder) {
        return args -> {
            if (!repository.existsByUsername("admin")) {
                repository.save(new AppUser("admin", encoder.encode("Admin@123"), "ADMIN"));
            }
            if (!repository.existsByUsername("user")) {
                repository.save(new AppUser("user", encoder.encode("User@123"), "USER"));
            }
        };
    }
}
