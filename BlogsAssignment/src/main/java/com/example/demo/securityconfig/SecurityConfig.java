package com.example.demo.securityconfig;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests()
            // allow swagger without login
            .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
            // public access for normal blogs controller
            .requestMatchers("/blogs/**").permitAll()
            // require authentication only for admin endpoints
            .requestMatchers("/adminblogs/**").authenticated()
            .anyRequest().permitAll()
            .and()
            .formLogin()
            .and()
            .httpBasic();

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.withUsername("admin")
                .password("{noop}admin123") // no encoder for demo
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }
}


