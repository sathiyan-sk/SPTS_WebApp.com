package com.trackerpro.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authz -> authz
                .requestMatchers(new AntPathRequestMatcher("/")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/index.html")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/Registration.html")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/forget.html")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/success.html")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/adminDashboard.html")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/auth/**")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/registrations/register")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/registrations/**")).hasRole("ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/api/dashboard/**")).hasRole("ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/api/users/**")).hasRole("ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/**/*.css")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/**/*.js")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/**/*.png")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/**/*.jpg")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/**/*.svg")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/h2-console/**")).permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())
            .headers(headers -> headers.frameOptions().sameOrigin()); // Updated for H2 console

        return http.build();
    }
}