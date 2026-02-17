package com.example.Spring_Security_Login_Register.Config;

import lombok.SneakyThrows;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.HttpSecurityBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {

    @Bean
    public BCryptPasswordEncoder pwdEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain security(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable()) // disable CSRF for POST requests
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/register").permitAll() // allow registration
                        .anyRequest().authenticated()                 // protect all other endpoints
                )
                .httpBasic(Customizer.withDefaults())           // keep default user for other endpoints
                .formLogin(form -> form.disable());             // disable default login page

        return http.build();
    }

}
