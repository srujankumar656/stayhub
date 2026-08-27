package com.stayhub.config;

import com.stayhub.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

       /* System.out.println("SecurityConfig Loaded");*/

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/api/auth/login",
                                "/api/users/register").permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/properties/**").permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/properties/*/room-types").permitAll()

                        .requestMatchers(HttpMethod.POST, "/api/properties/**").hasRole("OWNER")

                        .requestMatchers(HttpMethod.PUT, "/api/properties/**").hasRole("OWNER")

                        .requestMatchers(HttpMethod.DELETE, "/api/properties/**").hasRole("OWNER")

                        .requestMatchers(HttpMethod.POST, "/api/properties/*/room-types").hasRole("OWNER")

                        .requestMatchers(HttpMethod.PUT, "/api/room-types/**").hasRole("OWNER")

                        .requestMatchers(HttpMethod.DELETE, "/api/room-types/**").hasRole("OWNER")

                        .requestMatchers(HttpMethod.POST, "/api/bookings").hasRole("TENANT")

                        .requestMatchers(HttpMethod.GET, "/api/bookings/owner/pending").hasRole("OWNER")

                        .requestMatchers(HttpMethod.PUT, "/api/bookings/*/confirm").hasRole("OWNER")

                        .requestMatchers(HttpMethod.PUT, "/api/bookings/*/reject").hasRole("OWNER")

                        .requestMatchers(HttpMethod.PUT, "/api/bookings/*/cancel").hasRole("TENANT")

                        .requestMatchers("/api/admin/**").hasRole("ADMIN")

                        .anyRequest().authenticated()
                )
                .exceptionHandling(exception -> exception

                        .authenticationEntryPoint((request, response, authException) -> {

                            response.setStatus(HttpStatus.UNAUTHORIZED.value());
                            response.setContentType("application/json");

                            response.getWriter().write("""
            {
                "status": 401,
                "message": "Authentication is required"
            }
            """);
                        })

                        .accessDeniedHandler((request, response, accessDeniedException) -> {

                            response.setStatus(HttpStatus.FORBIDDEN.value());
                            response.setContentType("application/json");

                            response.getWriter().write("""
            {
                "status": 403,
                "message": "You are not authorized to perform this action"
            }
            """);
                        })
                )
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}

