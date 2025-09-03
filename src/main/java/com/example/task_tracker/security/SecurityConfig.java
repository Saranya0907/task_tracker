package com.example.task_tracker.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Configuration
public class SecurityConfig {

    @Autowired
    private UserDetailsService customUserDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .userDetailsService(customUserDetailsService) // ✅ FIX: link your custom service
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/users/create", "/login", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/tl/**").hasRole("TL")
                        .requestMatchers("/manager/**").hasRole("MANAGER")
                        .requestMatchers("/dashboard/**", "/status/**").hasRole("MEMBER")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login") // ✅ needs controller
                        .loginProcessingUrl("/login")
                        .usernameParameter("employeeId")
                        .passwordParameter("password")
                        .successHandler(customSuccessHandler())
                        .failureUrl("/login?error")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public AuthenticationSuccessHandler customSuccessHandler() {
        return new AuthenticationSuccessHandler() {
            @Override
            public void onAuthenticationSuccess(HttpServletRequest request,
                                                HttpServletResponse response,
                                                Authentication authentication)
                    throws IOException, ServletException {
                String role = authentication.getAuthorities().iterator().next().getAuthority();
                if (role.equals("ROLE_TL")) {
                    response.sendRedirect("/tl/dashboard");
                } else if (role.equals("ROLE_MANAGER")) {
                    response.sendRedirect("/manager/dashboard");
                } else {
                    response.sendRedirect("/dashboard"); // MEMBER
                }
            }
        };
    }
}
