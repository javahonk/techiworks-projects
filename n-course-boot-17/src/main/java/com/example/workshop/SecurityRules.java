package com.example.workshop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

@Configuration
public class SecurityRules {

    @Bean
    SecurityFilterChain rules(HttpSecurity http) throws Exception {
        var unauthorized = new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED);
        var path = PathPatternRequestMatcher.withDefaults();
        return http
                .authorizeHttpRequests(a -> a
                        .requestMatchers("/shop", "/shop.css", "/api.js").permitAll()
                        .requestMatchers("/status.html", "/status.js", "/status/*").permitAll()
                        .requestMatchers("/actuator/health/**").permitAll()
                        .requestMatchers("/actuator/**", "/staff/**").hasRole("OWNER")
                        .anyRequest().authenticated())
                .formLogin(Customizer.withDefaults())
                .csrf(c -> c.spa())
                .exceptionHandling(e -> e
                        .defaultAuthenticationEntryPointFor(unauthorized, path.matcher("/repairs/**"))
                        .defaultAuthenticationEntryPointFor(unauthorized, path.matcher("/staff/**")))
                .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
