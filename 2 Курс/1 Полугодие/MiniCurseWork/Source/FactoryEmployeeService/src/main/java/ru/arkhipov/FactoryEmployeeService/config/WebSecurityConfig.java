package ru.arkhipov.FactoryEmployeeService.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.session.HttpSessionEventPublisher;

import ru.arkhipov.FactoryEmployeeService.service.UserActionService;


@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Bean
    public static PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public SessionRegistry sessionRegistry() {

        return new SessionRegistryImpl();
    }

    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {

        return new HttpSessionEventPublisher();
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            UserActionService userActionService,
            SessionRegistry sessionRegistry) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/",
                                "/index",
                                "/register",
                                "/register/**"
                        ).permitAll()

                        .requestMatchers(
                                "/users",
                                "/users/**",
                                "/logs",
                                "/actuator",
                                "/actuator/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                "/addEmployeeForm",
                                "/saveEmployee",
                                "/showUpdateForm",
                                "/deleteEmployee",
                                "/specialties/add",
                                "/specialties/save",
                                "/specialties/edit",
                                "/specialties/delete"
                        ).hasAnyRole("USER", "ADMIN")

                        .requestMatchers(
                                "/list",
                                "/specialties",
                                "/calculation"
                        ).hasAnyRole("READ_ONLY", "USER", "ADMIN")

                        .anyRequest().authenticated()
                )
                .formLogin(form -> form

                        .loginPage("/login")
                        .loginProcessingUrl("/login")

                        .successHandler((request, response, authentication) -> {

                            userActionService.record(authentication.getName(), "LOGIN", "Successful login");

                            response.sendRedirect(request.getContextPath() + "/list");
                        })

                        .permitAll()
                )
                .logout(logout -> logout

                        .logoutUrl("/logout")
                        .permitAll()
                )
                .sessionManagement(session -> session

                        .maximumSessions(-1)
                        .sessionRegistry(sessionRegistry)
                        .expiredUrl("/login")
                );

        return http.build();
    }

}
