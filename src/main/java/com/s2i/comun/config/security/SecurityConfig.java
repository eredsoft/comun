package com.s2i.comun.config.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthConverter jwtAuthConverter;
    private final Environment environment;

    @Value("${security.skip:false}")
    private String springSecuritySkip;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        boolean skipSecurity = Boolean.parseBoolean(springSecuritySkip);

        if (!skipSecurity) {
            http
                    .csrf(AbstractHttpConfigurer::disable)
                    .authorizeHttpRequests(
                            (authorize) -> authorize
                                    .requestMatchers("/app/**").permitAll()
                                    .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                                    // .requestMatchers("/persons/**").permitAll()
//                                    .requestMatchers("/client/**").hasAnyRole("client_user", "client_admin")
//                                    .requestMatchers("/admin/**").hasRole("client_admin")
                                    .anyRequest().authenticated()

                    );
            http
                    .oauth2ResourceServer((oauth2) -> oauth2.jwt(jwtConfigurer ->
                            jwtConfigurer.jwtAuthenticationConverter(jwtAuthConverter)));

            http.sessionManagement(configurer ->
                    configurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        } else {
            http
                    .csrf(AbstractHttpConfigurer::disable)
                    .authorizeHttpRequests(
                            (authorize) -> authorize.anyRequest().permitAll()
                    );
        }
        return http.build();
    }

}
